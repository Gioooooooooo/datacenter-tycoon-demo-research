// Recover likely x64 RIP-relative references to known game strings from .text.
// Used when Ghidra analysis timed out before creating code/data cross-references.
// Emitted C is approximate Ghidra pseudocode, not original source.
import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.DecompInterface;
import ghidra.app.decompiler.DecompileResults;
import ghidra.program.model.address.Address;
import ghidra.program.model.listing.Function;
import ghidra.program.model.listing.FunctionManager;
import ghidra.program.model.listing.Instruction;
import ghidra.program.model.mem.Memory;
import ghidra.program.model.mem.MemoryBlock;
import ghidra.program.model.symbol.Reference;
import ghidra.program.model.symbol.ReferenceIterator;
import java.io.File;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class ExportGameFunctionsRIP extends GhidraScript {
    private static long signed32(byte[] b, int p) {
        int v = (b[p] & 0xff) | ((b[p + 1] & 0xff) << 8) |
                ((b[p + 2] & 0xff) << 16) | ((b[p + 3] & 0xff) << 24);
        return (long) v;
    }

    @Override
    public void run() throws Exception {
        File outFile = new File("C:/Users/gio/DataCenterTycoon_Research/DataCenterTycoon_Research/DECOMPILED_SAMPLES_RIP.c");
        PrintWriter out = new PrintWriter(outFile, "UTF-8");
        out.println("/* Ghidra-generated approximate pseudocode; not original source. */");
        out.println("/* Program: " + currentProgram.getName() + " */");
        out.flush();

        String[] keys = {
            "DatacenterCard", "DatacenterCell", "ContractsCard", "CoolingCapacityKW",
            "CoolingDemandKW", "CoolingSupplyKW", "CoolingCostPerSecond", "Kpi_Reputation",
            "CableRoute_PlanAutoRoute", "CableRoute_PlanManualRoute", "CableRoute_FindCellPath",
            "CableRoute_BuildGeometry", "CableRoute_BuildTube", "CableTool_Commit",
            "CableTool_ComputeAim", "CableTool_PlanAndShowPreview", "CableWallPass_Tick",
            "CoolingFactor", "CoolingLimiter", "BuildRackGrid", "BuildGenerator",
            "ResearchPoints", "ServerUpgradeBuildable", "TokenOverflowPrice",
            "UpdateFlopRevenueLoss", "DA_Build_ServerRack", "DA_Build_CoolingTower",
            "DA_Build_PowerDistributor8", "DCTSaveGame", "DCTFinanceSaveData"
        };

        Memory memory = currentProgram.getMemory();
        MemoryBlock[] blocks = memory.getBlocks();
        Map<Long, String> targets = new LinkedHashMap<>();
        for (String key : keys) {
            byte[][] encodings = { key.getBytes(StandardCharsets.UTF_8), key.getBytes("UTF-16LE") };
            for (byte[] pattern : encodings) {
                for (MemoryBlock block : blocks) {
                    String bn = block.getName().toLowerCase(Locale.ROOT);
                    if (!block.isInitialized() || !(bn.contains("rdata") || bn.equals(".data") || bn.contains("_rdata"))) continue;
                    Address cursor = block.getStart();
                    while (cursor != null && cursor.compareTo(block.getEnd()) <= 0 && !monitor.isCancelled()) {
                        Address found;
                        try { found = memory.findBytes(cursor, block.getEnd(), pattern, null, true, monitor); }
                        catch (Exception e) { break; }
                        if (found == null) break;
                        targets.put(found.getOffset(), key);
                        try { cursor = found.add(1); } catch (Exception e) { break; }
                    }
                }
            }
        }

        out.println("// Unique game-string targets: " + targets.size());
        Map<String, Function> candidates = new LinkedHashMap<>();
        int ripMatches = 0;
        final int chunkSize = 1024 * 1024;
        for (MemoryBlock block : blocks) {
            if (!block.isInitialized() || !block.isExecute()) continue;
            long size = block.getSize();
            for (long base = 0; base < size && !monitor.isCancelled(); base += chunkSize) {
                int count = (int) Math.min((long) chunkSize + 8, size - base);
                byte[] buf = new byte[count];
                Address chunk = block.getStart().add(base);
                try { memory.getBytes(chunk, buf, 0, count); } catch (Exception e) { continue; }
                for (int i = 0; i + 7 <= count; i++) {
                    int p = buf[i] & 0xff;
                    int op, modrm, dispAt, insnLen;
                    if (p >= 0x40 && p <= 0x4f) {
                        op = buf[i + 1] & 0xff;
                        if (op != 0x8d && op != 0x8b) continue;
                        modrm = buf[i + 2] & 0xff;
                        dispAt = i + 3;
                        insnLen = 7;
                    } else {
                        op = p;
                        if (op != 0x8d && op != 0x8b) continue;
                        modrm = buf[i + 1] & 0xff;
                        dispAt = i + 2;
                        insnLen = 6;
                    }
                    if ((modrm & 0xc7) != 0x05 || dispAt + 4 > count) continue;
                    Address source = chunk.add(i);
                    long target = source.getOffset() + insnLen + signed32(buf, dispAt);
                    String key = targets.get(target);
                    if (key == null) continue;
                    ripMatches++;
                    Instruction inst = getInstructionAt(source);
                    if (inst == null) {
                        disassemble(source);
                        inst = getInstructionAt(source);
                    }
                    if (inst == null) continue;
                    Reference[] refs = currentProgram.getReferenceManager().getReferencesFrom(source);
                    boolean confirmed = false;
                    for (Reference ref : refs) {
                        if (ref.getToAddress().getOffset() == target) confirmed = true;
                    }
                    if (!confirmed) continue;
                    Function f = currentProgram.getFunctionManager().getFunctionContaining(source);
                    if (f == null) {
                        try { f = createFunction(source, null); } catch (Exception e) { f = null; }
                    }
                    if (f != null && !f.isThunk()) candidates.put(f.getEntryPoint().toString(), f);
                    out.println("// RIP ref " + key + " from " + source + " -> " + Long.toHexString(target));
                    out.flush();
                }
            }
        }

        out.println("// RIP-relative opcode matches: " + ripMatches);
        out.println("// Candidate functions: " + candidates.size());
        out.flush();
        FunctionManager fm = currentProgram.getFunctionManager();
        DecompInterface decomp = new DecompInterface();
        decomp.toggleCCode(true);
        decomp.toggleSyntaxTree(false);
        decomp.setSimplificationStyle("decompile");
        decomp.openProgram(currentProgram);
        int emitted = 0;
        for (Function f : candidates.values()) {
            if (monitor.isCancelled() || emitted >= 30) break;
            out.println("\n/* ===== " + f.getName() + " @ " + f.getEntryPoint() + " ===== */");
            out.println("/* Signature: " + f.getSignature() + " */");
            out.flush();
            DecompileResults result = decomp.decompileFunction(f, 20, monitor);
            if (result != null && result.decompileCompleted() && result.getDecompiledFunction() != null) {
                out.println(result.getDecompiledFunction().getC());
                emitted++;
            } else out.println("/* Decompilation unavailable: " + (result == null ? "no result" : result.getErrorMessage()) + " */");
            out.flush();
        }
        decomp.dispose();
        out.println("\n/* Emitted " + emitted + " decompiled function(s). */");
        out.close();
        println("RIP matches=" + ripMatches + ", candidate functions=" + candidates.size() + ", pseudocode=" + emitted);
    }
}

// Search initialized memory directly for project-specific string literals.
// This is a fallback for cases where timed-out analysis did not define strings
// as Data objects. Any emitted C is Ghidra pseudocode, not original source.
import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.DecompInterface;
import ghidra.app.decompiler.DecompileResults;
import ghidra.program.model.address.Address;
import ghidra.program.model.listing.Function;
import ghidra.program.model.listing.FunctionManager;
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

public class ExportGameFunctionsMemory extends GhidraScript {
    @Override
    public void run() throws Exception {
        File outFile = new File("C:/Users/gio/DataCenterTycoon_Research/DataCenterTycoon_Research/DECOMPILED_SAMPLES_MEMORY.c");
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
        FunctionManager fm = currentProgram.getFunctionManager();
        Map<String, String> hits = new LinkedHashMap<>();
        Map<String, Function> chosen = new LinkedHashMap<>();
        int refCount = 0;

        for (String key : keys) {
            byte[][] encodings = {
                key.getBytes(StandardCharsets.UTF_8),
                key.getBytes("UTF-16LE")
            };
            for (byte[] pattern : encodings) {
                for (MemoryBlock block : blocks) {
                    if (!block.isInitialized()) continue;
                    String blockName = block.getName().toLowerCase(Locale.ROOT);
                    if (!(blockName.contains("rdata") || blockName.equals(".data") || blockName.contains("_rdata")))
                        continue;
                    Address cursor = block.getStart();
                    while (cursor != null && cursor.compareTo(block.getEnd()) <= 0 && !monitor.isCancelled()) {
                        Address found;
                        try {
                            found = memory.findBytes(cursor, block.getEnd(), pattern, null, true, monitor);
                        } catch (Exception e) { break; }
                        if (found == null) break;
                        String addr = found.toString();
                        hits.put(addr, key);
                        ReferenceIterator refs = currentProgram.getReferenceManager().getReferencesTo(found);
                        while (refs.hasNext()) {
                            Reference ref = refs.next();
                            refCount++;
                            Function f = fm.getFunctionContaining(ref.getFromAddress());
                            if (f != null && !f.isThunk())
                                chosen.put(f.getEntryPoint().toString(), f);
                        }
                        try { cursor = found.add(1); } catch (Exception e) { break; }
                    }
                }
            }
        }

        out.println("// Memory string hits: " + hits.size());
        for (Map.Entry<String, String> hit : hits.entrySet())
            out.println("// " + hit.getValue() + " @ " + hit.getKey());
        out.println("// References found: " + refCount);
        out.println("// Candidate functions: " + chosen.size());
        out.flush();

        DecompInterface decomp = new DecompInterface();
        decomp.toggleCCode(true);
        decomp.toggleSyntaxTree(false);
        decomp.setSimplificationStyle("decompile");
        decomp.openProgram(currentProgram);
        int emitted = 0;
        for (Function f : chosen.values()) {
            if (monitor.isCancelled() || emitted >= 30) break;
            out.println("\n/* ===== " + f.getName() + " @ " + f.getEntryPoint() + " ===== */");
            out.println("/* Signature: " + f.getSignature() + " */");
            out.flush();
            DecompileResults result = decomp.decompileFunction(f, 20, monitor);
            if (result != null && result.decompileCompleted() && result.getDecompiledFunction() != null) {
                out.println(result.getDecompiledFunction().getC());
                emitted++;
            } else {
                out.println("/* Decompilation unavailable: " + (result == null ? "no result" : result.getErrorMessage()) + " */");
            }
            out.flush();
        }
        decomp.dispose();
        out.println("\n/* Emitted " + emitted + " decompiled function(s). */");
        out.close();
        println("Memory hits=" + hits.size() + ", refs=" + refCount + ", functions=" + chosen.size() + ", pseudocode=" + emitted);
    }
}

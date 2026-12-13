// Export a small, evidence-driven decompiler sample from functions that reference
// project-specific game strings. This is approximate pseudocode, not original source.
import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.DecompInterface;
import ghidra.app.decompiler.DecompileResults;
import ghidra.program.model.listing.Data;
import ghidra.program.model.listing.DataIterator;
import ghidra.program.model.listing.Function;
import ghidra.program.model.listing.FunctionIterator;
import ghidra.program.model.listing.FunctionManager;
import ghidra.program.model.symbol.Reference;
import ghidra.program.model.symbol.ReferenceIterator;
import java.io.File;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Locale;

public class ExportGameFunctionsQuick extends GhidraScript {
    @Override
    public void run() throws Exception {
        File outFile = new File("C:/Users/gio/DataCenterTycoon_Research/DataCenterTycoon_Research/DECOMPILED_SAMPLES_QUICK.c");
        PrintWriter out = new PrintWriter(outFile, "UTF-8");
        out.println("/* Ghidra-generated approximate pseudocode samples. Not original source. */");
        out.println("/* Program: " + currentProgram.getName() + " */\n");
        FunctionManager fm = currentProgram.getFunctionManager();
        Map<String, Function> chosen = new LinkedHashMap<>();
        String[] keys = {"datacentercard", "datacentercell", "contractscard", "coolingcapacitykw", "coolingdemandkw", "coolingsupplykw", "coolingcostpersecond", "ai platform", "tokens/s", "racks rented", "automatic income", "research points", "model lab", "cloud contracts", "sla", "mainframe", "storage racks", "market events", "power", "cooling", "cablelayout_tick", "cablelayout_updatelayout", "cableroute_buildgeometry", "cableroute_buildtube", "cableroute_planautoroute", "cableroute_planmanualroute", "cableroute_findcellpath", "cableroute_tickcomponent", "cabletool_tick", "cabletool_commit", "cabletool_computeaim", "cabletool_planandshowpreview", "cabletool_updatecandidates", "cabletool_updatedrag", "cabletool_updatedragreach", "cabletool_updatehighlight", "cabletool_updatehover", "cabletool_updatepending", "cabletool_updateselection", "cabletool_updatevisuals", "cablewallpass_tick", "coolingfactor", "coolinglimiter", "buildrackgrid", "buildgenerator", "researchpoints", "serverupgradebuildable", "tokenoverflowprice", "updatefloprevenueloss"};
        DataIterator it = currentProgram.getListing().getDefinedData(true);
        while (it.hasNext() && chosen.size() < 80 && !monitor.isCancelled()) {
            Data d = it.next();
            String value;
            try { value = d.getDefaultValueRepresentation(); } catch (Exception e) { continue; }
            if (value == null) continue;
            String low = value.toLowerCase(Locale.ROOT);
            boolean match = false;
            for (String key : keys) { if (low.contains(key)) { match = true; break; } }
            if (!match) continue;
            ReferenceIterator refs = currentProgram.getReferenceManager().getReferencesTo(d.getAddress());
            while (refs.hasNext()) {
                Reference ref = refs.next();
                Function f = fm.getFunctionContaining(ref.getFromAddress());
                if (f != null && !f.isThunk()) {
                    chosen.put(f.getEntryPoint().toString(), f);
                    if (chosen.size() >= 80) break;
                }
            }
        }
        out.println("// Total functions discovered by Ghidra: ");
        int total = 0;
        FunctionIterator all = fm.getFunctions(true);
        while (all.hasNext()) { all.next(); total++; }
        out.println("// " + total + " functions in current analysis database");
        out.println("// Selected functions referencing game-domain strings: " + chosen.size() + "\n");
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
            DecompileResults result = decomp.decompileFunction(f, 45, monitor);
            if (result != null && result.decompileCompleted() && result.getDecompiledFunction() != null) {
                out.println(result.getDecompiledFunction().getC());
                emitted++;
            } else {
                out.println("/* Decompilation unavailable: " + (result == null ? "no result" : result.getErrorMessage()) + " */");
            }
        }
        decomp.dispose();
        out.println("\n/* Emitted " + emitted + " decompiled function(s). */");
        out.close();
        println("Exported " + emitted + " pseudocode samples to " + outFile.getAbsolutePath());
    }
}



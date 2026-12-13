import ghidra.app.script.GhidraScript;
import java.util.Map;

public class InspectAnalysisOptions extends GhidraScript {
    @Override
    public void run() throws Exception {
        Map<String, String> options = getCurrentAnalysisOptionsAndValues(currentProgram);
        println("--- Ghidra analysis options relevant to slow analyzers ---");
        for (String key : options.keySet()) {
            String low = key.toLowerCase();
            if (low.contains("entry") || low.contains("return") || low.contains("disassembl")) {
                println(key + " = " + options.get(key));
            }
        }
    }
}

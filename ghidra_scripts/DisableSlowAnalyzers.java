import ghidra.app.script.GhidraScript;
import java.util.Map;

public class DisableSlowAnalyzers extends GhidraScript {
    @Override
    public void run() throws Exception {
        Map<String, String> options = getCurrentAnalysisOptionsAndValues(currentProgram);
        boolean changed = false;
        for (String key : options.keySet()) {
            String low = key.toLowerCase();
            if (low.contains("non-returning functions - discovered") ||
                low.contains("decompiler switch analysis") ||
                low.contains("disassemble entry points")) {
                println("Disabling slow analyzer option: " + key + " (was " + options.get(key) + ")");
                setAnalysisOption(currentProgram, key, "false");
                changed = true;
            }
        }
        if (!changed) {
            println("No matching analyzer enablement options found. Matching option names:");
            for (String key : options.keySet()) {
                String low = key.toLowerCase();
                if (low.contains("non-return") || low.contains("decompiler") || low.contains("entry point"))
                    println(key + " = " + options.get(key));
            }
        }
    }
}

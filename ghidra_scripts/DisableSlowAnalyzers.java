import ghidra.app.script.GhidraScript;
import java.util.Map;

public class DisableSlowAnalyzers extends GhidraScript {
    @Override
    public void run() throws Exception {
        Map<String, String> options = getCurrentAnalysisOptionsAndValues(currentProgram);
        boolean changed = false;
        for (String key : options.keySet()) {
            String low = key.toLowerCase();
            // Change only analyzer enablement toggles. Sub-options such as
            // timeout seconds and thresholds are numeric and must not be set
            // to the boolean string "false".
            if (low.equals("non-returning functions - discovered") ||
                low.equals("decompiler switch analysis") ||
                low.equals("disassemble entry points")) {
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

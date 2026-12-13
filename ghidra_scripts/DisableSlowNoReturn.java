import ghidra.app.script.GhidraScript;
import java.util.Map;

public class DisableSlowNoReturn extends GhidraScript {
    @Override
    public void run() throws Exception {
        Map<String, String> options = getCurrentAnalysisOptionsAndValues(currentProgram);
        boolean changed = false;
        for (String key : options.keySet()) {
            if (key.toLowerCase().contains("non-return") || key.toLowerCase().contains("noreturn")) {
                println("Disabling analysis option: " + key + " (was " + options.get(key) + ")");
                setAnalysisOption(currentProgram, key, "false");
                changed = true;
            }
        }
        if (!changed) println("No no-return analysis option found; available keys containing 'return':");
        if (!changed) for (String key : options.keySet()) if (key.toLowerCase().contains("return")) println(key + " = " + options.get(key));
    }
}

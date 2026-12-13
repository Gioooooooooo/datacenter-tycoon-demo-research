# Decompilation limit — proof and exact boundary

## Summary

The installed demo can be inspected as a native executable, but the original project source and full Blueprint graph cannot be faithfully reconstructed from this installation alone. The limit is demonstrated by the executable's own debug metadata, a missing matching PDB, an observed Ghidra analysis timeout, and unparsed IoStore containers.

## Evidence from the executable

- Main binary: `AITycoon/Binaries/Win64/AITycoonDemo-Win64-Shipping.exe`.
- Size: 177,851,136 bytes; AMD64 PE32+.
- Build: Unreal Engine 5.8 Shipping (`++UE5+Release-5.8-CL-58210709`).
- `.text` section raw size: 130,835,968 bytes; `.rdata`: 35,335,168 bytes.
- PE debug directory contains an RSDS CodeView record naming `AITycoonDemo-Win64-Shipping.pdb`, age 1, GUID `ab677652-2a43-487b-d12a-b102081f0fb7`.
- The matching PDB is not present in the installed game tree.
- Ghidra log explicitly reports: `Skipping PDB processing: failed to locate PDB file in configured locations (PdbUniversalAnalyzer)`.
- The first full Ghidra headless analysis attempt ended with: `Analysis timed out at 600 seconds. Processing not completed for file ...` The PE import itself succeeded and the project was saved, but complete auto-analysis was not achieved.
- No `.cpp`, `.h`, `.hpp`, `.uproject`, or `.pdb` files were found in the installed game tree.

## What was recovered successfully

1. PE identity, section table, imports, debug-directory metadata, and build version.
2. A genuine x64 disassembly excerpt from the PE entry point (`ENTRYPOINT_DISASSEMBLY.txt`). This is machine code, not original source.
3. 6,913 unique matching game-domain strings recovered from `.rdata`, `_RDATA`, and `.data` (`GAME_SPECIFIC_STRINGS.md`).
4. Project-specific UI/reflection identifiers and detailed help text describing rack roles, projects/products, cloud contracts and SLAs, reputation, mining, AI platform operations, model training, staff, cooling/power, bots, and Project AGI.
5. PAK footer and IoStore TOC header fields (`PACKAGE_HEADER_EVIDENCE.md`).
6. One real splash image from the installed demo and 23 official Steam-store screenshots, separately labelled by provenance.

## What native decompilation can and cannot provide

| Output | Status | Reason |
|---|---|---|
| PE metadata / imports / sections | Recovered | Present in the executable |
| Printable strings / reflection names | Partially recovered | Present in native data sections |
| x64 instruction disassembly | Recovered for selected code | Machine instructions remain in `.text` |
| C-like pseudocode | Possible for selected functions; not yet a verified gameplay-function deliverable | Needs reliable function discovery and decompiler analysis; Ghidra analysis timed out |
| Original C++ names / source lines | Not available from this copy | Matching PDB is absent |
| Original comments / formatting / source structure | Not recoverable from machine code | Removed during compilation |
| Original Blueprint visual graphs | Not recovered | Compiled native code and IoStore headers do not reconstruct the editor graph |
| Asset names/classes/meshes/materials | Not yet enumerated | IoStore index has not been parsed with compatible tooling |
| Full gameplay tick order and formulas | Not proven | Strings describe concepts, not executable control-flow semantics |

## IoStore boundary

The install contains `AITycoon-Windows.pak`, `AITycoon-Windows.utoc`, `AITycoon-Windows.ucas`, `global.utoc`, and `global.ucas`. The PAK footer and TOC header have been inspected. The main TOC exposes raw fields corresponding to an entry count of 3,951 and compressed-block count of 9,504; these are not a verified asset listing.

The installed game tree did not contain `UnrealPak.exe` or `IoStoreUtilities.exe`, and no matching UE 5.8 parser was available in the environment. The `.sig` companion file is not sufficient evidence that content is encrypted. Encryption status remains unverified. No encryption key was guessed, and no DRM bypass or circumvention was attempted.

## What would move the boundary

- The exact matching PDB from the developer/build pipeline would restore native symbol names and source-line mappings where available.
- An authorized UE 5.8 project build or source checkout would provide original C++ and Blueprint source directly.
- A compatible UE 5.8 IoStore parser, and developer-authorized keys if package metadata proves encryption, would enable package enumeration and legitimate asset inspection.
- A working launch/play session would allow direct validation of timing, formulas, and demo-specific feature reachability.

## Bottom line

The evidence proves the limit is **not “nothing can be decompiled.”** Native instructions and strings are recoverable, and selected functions can in principle be rendered as approximate pseudocode. The proven limit for this installed copy is that there is no matching PDB or source tree, full Ghidra analysis timed out, and packaged Unreal assets have not been enumerated. Claiming recovered original source, full Blueprint graphs, or exact game logic would go beyond the evidence.

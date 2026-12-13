# Code Analysis

## Confirmed build

- DataCenter Tycoon / Baqu.
- Unreal Engine 5.8 Shipping build.
- Main executable is a 177,851,136-byte AMD64 PE32+ image.
- `.text` contains approximately 130.8 MB of native compiled code.
- The executable references an external PDB named `AITycoonDemo-Win64-Shipping.pdb` (RSDS, age 1, GUID `ab677652-2a43-487b-d12a-b102081f0fb7`). That PDB is absent from the install.
- Ghidra 12.1.3 explicitly skipped PDB processing because the matching PDB could not be located.

## What was recovered

- PE headers, sections, imports, debug metadata, and selected readable strings.
- 6,913 unique game-domain string matches across `.rdata`, `_RDATA`, and `.data` (see `GAME_SPECIFIC_STRINGS.md`). These include project UI identifiers and text describing rack roles, projects, cloud contracts, SLAs, reputation, mining, AI platform economics, staff, cooling, power, storage, bots, and Project AGI.
- A short entrypoint disassembly is in `ENTRYPOINT_DISASSEMBLY.txt`.
- A Ghidra headless project was created at `C:\Users\gio\dc_tycoon_ghidra\DataCenterTycoon`; import succeeded, but the first full analysis pass timed out at 600 seconds. No game-specific function pseudocode is claimed. See `DECOMPILATION_LIMIT.md` for the missing-PDB and timeout evidence.

## Boundary

This is a compiled Shipping binary, not the original source. Ghidra/Capstone can recover instructions and approximate pseudocode, but cannot restore comments, source layout, original local variable names, exact C++ templates/macros, or the original Blueprint visual graphs. The absent matching PDB removes the main source of native symbol names and source-line mappings. Package-level Blueprint recovery requires parsing the IoStore assets separately.

No DRM bypass, key guessing, or encryption circumvention was attempted. No complete proprietary source tree is claimed or reproduced.


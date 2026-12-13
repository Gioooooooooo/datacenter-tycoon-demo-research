# PDB and debug metadata

- CodeView debug record type: RSDS (PE debug type 2).
- Referenced PDB: `AITycoonDemo-Win64-Shipping.pdb`.
- PDB age: 1.
- PDB GUID bytes: `52 76 67 AB 43 2A 7B 48 D1 2A B1 02 08 1F 0F B7`.
- PDB exists in the installed game directory: **No**.
- Ghidra PDB analyzer result: `Skipping PDB processing: failed to locate PDB file in configured locations`.
- Additional debug records: POGO (type 12), VC feature (type 13), and repro (type 16).

The RSDS record is a reference to external symbols, not the symbols themselves. The absent PDB explains why a decompiler cannot restore original names and source lines from this installed build.

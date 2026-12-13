from pathlib import Path
p=Path(r'''C:\Program Files (x86)\Steam\steamapps\common\DataCenter Tycoon Demo\DataCenterTycoon_Research\NATIVE_BINARY_ANALYSIS.md''')
s=p.read_text(encoding='utf-8')
a=s.index('## Debug directory')
b=s.index('## Readable string sample',a)
replacement='''## Debug directory\n\n- CodeView record type: `RSDS` (type 2).\n- Referenced PDB: `AITycoonDemo-Win64-Shipping.pdb`.\n- PDB GUID: `ab677652-2a43-487b-d12a-b102081f0fb7`; age: `1`.\n- Additional records: POGO (type 12), VC feature (type 13), and repro (type 16).\n- The PDB is not present in the installed game tree. Ghidra logged that it skipped PDB processing because it could not locate the file.\n\n'''
p.write_text(s[:a]+replacement+s[b:],encoding='utf-8')

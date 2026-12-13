import pefile, re, pathlib, mmap
p=pathlib.Path(r'''C:\Program Files (x86)\Steam\steamapps\common\DataCenter Tycoon Demo\AITycoon\Binaries\Win64\AITycoonDemo-Win64-Shipping.exe''')
out=pathlib.Path(r'''C:\Program Files (x86)\Steam\steamapps\common\DataCenter Tycoon Demo\DataCenterTycoon_Research''')
pe=pefile.PE(str(p), fast_load=True); pe.parse_data_directories(directories=[pefile.DIRECTORY_ENTRY['IMAGE_DIRECTORY_ENTRY_IMPORT'],pefile.DIRECTORY_ENTRY['IMAGE_DIRECTORY_ENTRY_DEBUG'],pefile.DIRECTORY_ENTRY['IMAGE_DIRECTORY_ENTRY_BASERELOC']])
lines=['# Native executable: static analysis evidence','',f'- File size: {p.stat().st_size:,} bytes',f'- Machine: `0x{pe.FILE_HEADER.Machine:04X}` (AMD64 expected `0x8664`)',f'- COFF timestamp: `{pe.FILE_HEADER.TimeDateStamp}`',f'- Optional-header magic: `0x{pe.OPTIONAL_HEADER.Magic:04X}`',f'- Image base: `0x{pe.OPTIONAL_HEADER.ImageBase:X}`',f'- Entry point RVA: `0x{pe.OPTIONAL_HEADER.AddressOfEntryPoint:X}`',f'- Section count: {len(pe.sections)}','','## Sections','','| Section | Virtual size | Raw size | Entropy |','|---|---:|---:|---:|']
for s in pe.sections:
 n=s.Name.rstrip(b'\0').decode('ascii','replace'); lines.append(f'| `{n}` | {s.Misc_VirtualSize:,} | {s.SizeOfRawData:,} | {s.get_entropy():.3f} |')
lines += ['', '## Imported DLLs','']
for d in getattr(pe,'DIRECTORY_ENTRY_IMPORT',[]):
 fs=[(x.name or b'').decode('ascii','replace') if x.name else f'ordinal_{x.ordinal}' for x in d.imports]
 lines += [f'### `{d.dll.decode("ascii","replace")}`',', '.join(fs[:90])]
lines += ['', '## Debug directory','','']
for d in getattr(pe,'DIRECTORY_ENTRY_DEBUG',[]):
 try:
  cv=d.entry.POINTER_TO_RAW_DATA; size=d.entry.SIZE_OF_DATA; data=p.read_bytes()[cv:cv+min(size,256)]
  lines.append(f'- Type `{d.entry.Type}`, data size `{size}`, bytes `{data[:48].hex()}`')
  if data[:4]==b'RSDS': lines.append(f'  - CodeView PDB GUID+age present; PDB path: `{data[24:].split(bytes([0]))[0].decode("utf-8","replace")}`')
 except Exception as e: lines.append(f'- Debug entry parse issue: {e}')
lines += ['', '## Readable string sample (read-only .rdata scan)','','']
sec=next((s for s in pe.sections if s.Name.rstrip(b'\0')==b'.rdata'),None)
if sec:
 with p.open('rb') as f:
  f.seek(sec.PointerToRawData); data=f.read(sec.SizeOfRawData)
 vals=[]
 for m in re.finditer(rb'[\x20-\x7e]{8,}',data):
  x=m.group().decode('ascii','replace')
  if re.search(r'(?i)Unreal|Blueprint|UObject|GameMode|GameInstance|SaveGame|Steam|DirectML|ONNX|AITycoon|DataCenter|Tycoon|Server|Rack|Power|Cooling|Widget|UMG|Tick|Contract|Research',x): vals.append(x[:240])
 for x in list(dict.fromkeys(vals))[:300]: lines.append(f'- `{x}`')
lines += ['', '## Interpretation and decompilation boundary','', 'The PE sections contain compiled native code (`.text`) and runtime data. Ghidra can translate reachable machine-code functions into approximate C-like pseudocode. It cannot reconstruct original source comments, local variable names, source file layout, templates/macros, or exact Blueprint graphs from this executable alone. Unreal reflection metadata and packaged assets may provide class/property names, but the native binary remains a compiled Shipping build. Absence of a PDB/CodeView record is strong evidence that matching native debug symbols are not embedded in this executable; it does not rule out a separate private PDB held by the developer.']
(out/'NATIVE_BINARY_ANALYSIS.md').write_text('\n'.join(lines),encoding='utf-8')
print('\n'.join(lines[:100])); print('Saved',out/'NATIVE_BINARY_ANALYSIS.md')

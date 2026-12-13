import pefile, re, pathlib, collections, math
p=pathlib.Path(r'''C:\Program Files (x86)\Steam\steamapps\common\DataCenter Tycoon Demo\AITycoon\Binaries\Win64\AITycoonDemo-Win64-Shipping.exe''')
out=pathlib.Path(r'''C:\Program Files (x86)\Steam\steamapps\common\DataCenter Tycoon Demo\DataCenterTycoon_Research''')
pe=pefile.PE(str(p), fast_load=False)
lines=['# Native Executable Static Analysis','',f'- File: `{p.name}`',f'- Machine: `0x{pe.FILE_HEADER.Machine:04X}`',f'- PE timestamp: `{pe.FILE_HEADER.TimeDateStamp}`',f'- Optional header magic: `0x{pe.OPTIONAL_HEADER.Magic:04X}`',f'- Image base: `0x{pe.OPTIONAL_HEADER.ImageBase:X}`',f'- Entry point RVA: `0x{pe.OPTIONAL_HEADER.AddressOfEntryPoint:X}`',f'- Sections: `{len(pe.sections)}`','', '## Section layout','', '| Name | Virtual size | Raw size | Entropy |', '|---|---:|---:|---:|']
for s in pe.sections: lines.append(f'| `{s.Name.rstrip(bytes([0])).decode(errors="replace")}` | {s.Misc_VirtualSize:,} | {s.SizeOfRawData:,} | {s.get_entropy():.3f} |')
lines += ['', '## Imported DLLs and functions','']
if hasattr(pe,'DIRECTORY_ENTRY_IMPORT'):
 for d in pe.DIRECTORY_ENTRY_IMPORT:
  lines.append(f'### {d.dll.decode(errors="replace")}')
  fs=[(i.name or b'ordinal').decode(errors='replace') if isinstance(i.name,bytes) else str(i.ordinal) for i in d.imports]
  lines.append(', '.join(fs[:120]) or '(no named imports)')
else: lines.append('(No import directory decoded)')
raw=p.read_bytes(); strings=[m.group().decode('ascii','replace') for m in re.finditer(rb'[\x20-\x7e]{7,}',raw)]
pat=re.compile(r'(?i)(Unreal|EngineVersion|AITycoon|DataCenter|Blueprint|UObject|GameMode|GameInstance|SaveGame|Server|Rack|Power|Cooling|GPU|CPU|RAM|Memory|Research|Money|Contract|Widget|UMG|ONNX|Steam|DirectML|NNE|Tick|Build|Tycoon)')
hits=list(dict.fromkeys(x for x in strings if pat.search(x)))
lines += ['', '## Selected readable ASCII strings', '', f'- Printable ASCII runs >=7 chars: {len(strings):,}', f'- Relevant-looking unique strings shown: {len(hits):,}', '']
lines += [f'- `{x[:240]}`' for x in hits[:500]]
(out/'NATIVE_BINARY_ANALYSIS.md').write_text('\n'.join(lines),encoding='utf-8')
print('\n'.join(lines[:55])); print(f'\nSaved full report: {out/"NATIVE_BINARY_ANALYSIS.md"}')

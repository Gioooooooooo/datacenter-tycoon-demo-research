import pefile,re,pathlib,collections
p=pathlib.Path(r'''C:\Program Files (x86)\Steam\steamapps\common\DataCenter Tycoon Demo\AITycoon\Binaries\Win64\AITycoonDemo-Win64-Shipping.exe'''); out=pathlib.Path(r'''C:\Program Files (x86)\Steam\steamapps\common\DataCenter Tycoon Demo\DataCenterTycoon_Research'''); pe=pefile.PE(str(p),fast_load=True)
rx=re.compile(r'(?i)(DataCenter Tycoon|Datacenter(Card|Cell)|Contracts(Card|Count|Empty)?|Cooling(Capacity|Demand|Supply|Cost|Route|Source|Summary|Table|Limiter|Factor|Failure)|CpuMesh|CpuMultiplier|GpuPips|rack|contract|offer|mail|tutorial step|research|upgrade|\$/s|\$/min|automatic income|running costs|reputation|tokens/s|power|cooling|network links|cable|machine|storage rack|server|AI platform|cloud contracts|datacenter|facility|capacity|demand|supply|price|income|expense|revenue|profit|customer|worker|employee|generator|battery|temperature|heat)')
found=collections.defaultdict(set)
for s in pe.sections:
 n=s.Name.rstrip(b'\0').decode('ascii','replace')
 if n not in ('.rdata','_RDATA','.data'): continue
 data=s.get_data()
 for pat,enc in [(rb'[\x20-\x7e]{5,}','ascii'),(rb'(?:[\x20-\x7e]\x00){5,}','utf-16le')]:
  for m in re.finditer(pat,data):
   x=m.group().decode(enc,'replace').strip()
   if rx.search(x): found[n].add(x[:260])
allv=sorted(set.union(*found.values()) if found else set(),key=str.casefold)
lines=['# Game-domain strings recovered from the Shipping executable','', 'Method: read-only scan of PE `.rdata`, `_RDATA`, and `.data` for printable ASCII/UTF-16LE strings. These are embedded identifiers, UI/diagnostic format strings, and metadata; not complete code or proof that each feature is reachable in this demo.','',f'- Unique matching strings: **{len(allv):,}**','']
for title,pat in [('Product identity',r'(?i)DataCenter Tycoon|Datacenter(Card|Cell)'),('Economy / contracts / progression',r'(?i)\$/s|\$/min|automatic income|running costs|reputation|offers|contracts|research|upgrade|mails|tutorial step|cloud contracts|AI platform|rewards|products|expenses|income|price|revenue|profit'),('Datacenter / infrastructure / cooling',r'(?i)rack|cooling|power|cable|network links|server|datacenter|facility|capacity|demand|supply|temperature|heat|generator|battery|machine|storage'),('Hardware / compute',r'(?i)CpuMesh|CpuMultiplier|GpuPips|\bCPU\b|\bGPU\b|RAM|memory|compute|tokens/s')]:
 vals=[x for x in allv if re.search(pat,x)]
 lines += [f'## {title} ({len(vals)} strings)','']
 for x in vals[:1200]: lines.append(f'- `{x}`')
 if len(vals)>1200: lines.append(f'- … {len(vals)-1200} additional matches omitted from this readable excerpt.')
lines += ['', '## High-confidence examples','', '- `DatacenterCard`, `DatacenterCell`, and `ContractsCard` are project-specific UI/data identifiers.', '- `CoolingCapacityKW`, `CoolingDemandKW`, `CoolingSupplyKW`, `CoolingCostPerSecond`, `CoolingRoute`, `CoolingSource`, and `CoolingSummary` indicate cooling-system data/logic names.', '- Format strings mention offers, contracts, rented racks, reputation, mail/tutorial/research/upgrade counts, machine condition, rack restoration, power, cooling, network links, and cable routes.', '- Economic diagnostics include income per second/minute, expected versus paid amounts, running costs, automatic income, rewards, and products.', '- One embedded format string reads: `DataCenter Tycoon ... %d cores, %.0f GB ...` indicating a hardware/specification display string.', '', 'These strings provide much better evidence of game feature areas than the generic Unreal engine symbols, but they do not disclose exact formulas or execution order.']
(out/'GAME_SPECIFIC_STRINGS.md').write_text('\n'.join(lines),encoding='utf-8')
print('total unique',len(allv));
for title,pat in [('economy',r'(?i)\$/s|\$/min|automatic income|running costs|reputation|offers|contracts|research|upgrade|mails|tutorial step|cloud contracts|AI platform|rewards|products'),('infra',r'(?i)rack|cooling|power|cable|network links|server|datacenter|facility|capacity|demand|supply|temperature|heat|generator|battery|machine|storage'),('hardware',r'(?i)CpuMesh|CpuMultiplier|GpuPips|\bCPU\b|\bGPU\b|RAM|memory|compute|tokens/s')]: print(title,sum(1 for x in allv if re.search(pat,x)))
print('saved',out/'GAME_SPECIFIC_STRINGS.md')

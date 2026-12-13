# Sanitized GVAS save schema

Parsed locally from the game-created save using the UE5.8 GVAS header/property-tag layout. Only property names, types, and nested struct layouts are recorded here. No player name, saved balances, mail text, outfit values, or raw save payload is included.

## Header and root

- Magic: `GVAS`
- Save-game version: `3`
- UE4 package version: `522`
- UE5 package version: `1018`
- Engine: `5.8.3`, changelist `58210709`, branch `++UE5+Release-5.8`
- Custom-version entries: `91`
- Root class: `/Script/AITycoon.DCTSaveGame`
- UE5.4+ post-class header byte: present (`0`)
- Root properties: `Version` (`IntProperty`), `Info` (`StructProperty` → `DCTSaveInfo`), `Data` (`StructProperty` → `DCTSaveData`)

## `DCTSaveInfo`

| Field | Type |
|---|---|
| `Slot` | `StrProperty` |
| `Name` | `StrProperty` |
| `Created` | native serialized struct |
| `LastSaved` | native serialized struct |
| `PlaySeconds` | `DoubleProperty` |
| `Money` | `Int64Property` |
| `bDemo` | `BoolProperty` |

## `DCTSaveData`

| Field | Type / nested schema |
|---|---|
| `Money` | `Int64Property` |
| `Finance` | `DCTFinanceSaveData` |
| `bProductRatesChecked` | `BoolProperty` |
| `XPMarks` | array of `NameProperty` |
| `Models` | array of `DCTAIModel` |
| `Mails` | array of `DCTMail` |
| `TutorialStep` | `IntProperty` |
| `TutorialChainStep` | `IntProperty` |
| `NextMailId` | `IntProperty` |
| `bSplitterRulesApplied` | `BoolProperty` |
| `Players` | array of `DCTSavePlayer` |
| `ParcelTray` | array of `DCTItemStack` |
| `Staff` | `DCTSaveStaff` |
| `Market` | `DCTSaveMarket` |
| `Cloud` | `DCTSaveCloud` |
| `Agi` | `DCTSaveAgi` |
| `Guide` | `DCTSaveGuide` |

### Finance ledger

`DCTFinanceSaveData` contains `bValid`, a `History` array of `DCTFinanceMinute`, `Current`, and `ElapsedSeconds`. A finance-minute entry contains:

- `Minute`
- `Products`
- `InvestorBonus`
- `Sales`
- `Power`
- `Cooling`
- `Hardware`
- `Construction`
- `Location`
- `Other`
- `Platform`
- `Marketing`
- `Supplies`
- `Staff`
- `Mining`
- `Cloud`

All ledger amounts above are `Int64Property`; `Minute` is an `IntProperty`. This gives the Roblox economy a concrete category breakdown for historical income/expense accounting. It does not establish how each category is calculated.

### AI model record

`DCTAIModel` contains `ID`, `Name`, `GenerationId`, `Tier`, `Settings`, `Quality`, `Speed`, `Viral`, `Flop`, `Benchmark`, `TrainedBy`, `FineTune`, and `TrainingTokens`. `Settings` contains `Size`, `Data`, `Focus`, and `Alignment`.

### Mail record

`DCTMail` contains `ID`, `Sender`, `Subject`, `Body`, `Category`, `Time`, `LineId`, and `Lesson`. Text contents are deliberately not copied.

### Player record

`DCTSavePlayer` contains `PlayerName`, `Stats`, and `Outfit`. `Stats` contains `Interactions`, `MoneyEarned`, `MoneySpent`, `RepairsDone`, and `BladesBuilt`. `Outfit` contains a `Pieces` array. Player-name and outfit values are deliberately not copied.

### Item tray record

`DCTItemStack` contains `Item`, `State`, `Count`, and `Instance`.

### Other saved systems

- `DCTSaveStaff`: `Policy`, `Clock`, `NextPoachAt`; `Policy` includes `TokenReserve`.
- `DCTSaveMarket`: `Clock`.
- `DCTSaveCloud`: `bValid`, `Clock`.
- `DCTSaveAgi`: `bValid`, `Clock`, `LaunchStartUsers`.
- `DCTSaveGuide`: `BuiltDefinitions` array of `NameProperty`.

## Port implications

1. Roblox saves should preserve a versioned root with a `Data` payload and explicit system subrecords rather than one unstructured blob.
2. The finance history model should record per-minute buckets and the same broad categories, while keeping actual calculation formulas in the simulation services.
3. AI model records need quality/performance dimensions and training metadata, not just a model display name.
4. Tutorial progress, mails, player stats, tray stacks, staff policy, market, cloud, AGI, and built-definition names are distinct persistent systems.
5. Keep the save payload private; this repository contains only the sanitized schema.

## Parser confidence

The header, root structs, field names, property types, and nested record names were parsed successfully from a 32,873-byte game-created GVAS save. Some fields are native serialized structs and were intentionally recorded only as native blobs; their internal layouts were not guessed. The game-created save was read-only and was not modified.

# File Inventory

Root: `C:\Program Files (x86)\Steam\steamapps\common\DataCenter Tycoon Demo`

## Main files

| Relative path | Size (bytes) | Notes |
|---|---:|---|
| `AITycoonDemo.exe` | 181,504 | Launcher/bootstrapper; PE executable |
| `AITycoon/Binaries/Win64/AITycoonDemo-Win64-Shipping.exe` | 177,851,136 | Main Shipping executable |
| `AITycoon/Content/Paks/AITycoon-Windows.pak` | 91,672,699 | Pak container |
| `AITycoon/Content/Paks/AITycoon-Windows.utoc` | 608,182 | IoStore container index |
| `AITycoon/Content/Paks/AITycoon-Windows.ucas` | 264,727,344 | IoStore container data |
| `AITycoon/Content/Paks/AITycoon-Windows.sig` | 6,124 | Container signature-related file |
| `AITycoon/Content/Paks/global.utoc` | 2,918 | Global IoStore index |
| `AITycoon/Content/Paks/global.ucas` | 3,443,728 | Global IoStore data |
| `Engine/Extras/Redist/en-us/vc_redist.x64.exe` | 18,569,648 | VC++ x64 redistributable |
| `Engine/Plugins/NNE/NNERuntimeORT/Binaries/ThirdParty/Onnxruntime/Win64/onnxruntime.dll` | 17,338,393 | ONNX Runtime dependency |
| `AITycoon/Binaries/Win64/DML/x64/DirectML.dll` | 18,538,488 | DirectML dependency |
| `Engine/Binaries/ThirdParty/Steamworks/Steamv164/Win64/steam_api64.dll` | 327,792 | Steamworks runtime |

## Extension counts

- DLL: 22
- TXT: 9
- EXE: 4
- UCAS: 2
- UTOC: 2
- INI: 1
- BIN: 1
- CUR: 1
- SIG: 1
- PAK: 1
- BMP: 1

The full recursive inventory can be regenerated from the installation directory. No loose `.uasset` or `.umap` content was found in the first extension summary; game content is packaged in containers.
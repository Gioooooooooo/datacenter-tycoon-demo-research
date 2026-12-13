# Package Analysis

## Containers observed

| File | Size | Observation |
|---|---:|---|
| `AITycoon-Windows.pak` | 91,672,699 bytes | Unreal PAK magic `0x5A6F12E1`, footer version 12 |
| `AITycoon-Windows.utoc` | 608,182 bytes | IoStore TOC, header version 8, header size 144 bytes |
| `AITycoon-Windows.ucas` | 264,727,344 bytes | IoStore payload |
| `global.utoc` | 2,918 bytes | Global IoStore TOC |
| `global.ucas` | 3,443,728 bytes | Global IoStore payload |
| `AITycoon-Windows.sig` | 6,124 bytes | Signature-related companion file |

## Parsed footer/header evidence

- PAK index offset: `91,342,542`.
- PAK index size: `78,784`.
- PAK index SHA-1: `80e06d81ff2777bdf69131ccba485bc9be56e7`.
- PAK compression method label: `Oodle`.
- Main IoStore TOC reports 3,951 entry-count field and 9,504 compressed-block-count field (raw little-endian header fields).

## Status and limitations

The archive entries have not yet been listed or extracted. The PAK footer and IoStore header do not alone establish the encryption state of all content; `.sig` does not prove encryption. A matching UE 5.8 IoStore/Pak inspection tool was not installed in the game directory or PATH. No encryption key was sought or guessed. See `PACKAGE_HEADER_EVIDENCE.md` for raw observations.

## CUE4Parse mount probe (2026-12-13)

Installed the self-contained `uex` 0.1.0 CLI (built on CUE4Parse) outside the repository at `%LOCALAPPDATA%\uex-bin\uex.exe`. `uex setup detect` correctly identified the game root, `AITycoon\Content\Paks`, IoStore, and `GAME_UE5_8` from the executable's `++UE5+Release-5.8` marker. Downloaded the supported Oodle and zlib-ng native decompression libraries to `%APPDATA%\uex\natives`.

`uex setup probe --paks ... --version GAME_UE5_8` returned `needs_aes`: zero archives mounted, two archives locked, and one required key GUID `00000000000000000000000000000000` (main key) for `AITycoon-Windows.utoc` and `AITycoon-Windows.pak`. No key was supplied, searched for, or guessed. As a result, the probe saw zero files/packages and could not test mappings or export assets. The `.usmap` mapping requirement remains untested until the container is legitimately unlocked. The two global container files were not reported as mounted by this probe.

The executable string scan independently identifies 36 unique `/Game/DCT/` asset object paths, including 17 build-data definitions and 14 meshes; see `ASSET_PATH_INVENTORY.md`. These are path references only, not extracted package payloads.

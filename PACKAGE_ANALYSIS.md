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

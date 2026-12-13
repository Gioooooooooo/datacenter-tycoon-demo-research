# Package inspection evidence

- PAK magic: `0x5A6F12E1`.
- PAK footer version: `12`.
- PAK index offset: `91,342,542`.
- PAK index size: `78,784`.
- PAK index SHA-1: `80e06d81ff2777bdf69131ccba485bc9be56e7`.
- Compression-method label in footer: `Oodle`.
- IoStore TOC magic: `2d3d3d2d` repeated four times.
- IoStore TOC version field: `8`.
- IoStore TOC header size: `144` bytes.
- Main IoStore TOC entry count field: `3,951`.
- Main IoStore compressed-block count field: `9,504`.

The IoStore TOC fields above are raw little-endian header observations. They are not a complete parsed inventory. Encryption flags/keys have not been conclusively interpreted; the presence of `.sig` does not establish encryption. The index and payload have not been unpacked.

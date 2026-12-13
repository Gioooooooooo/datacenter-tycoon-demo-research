# Engine and Runtime

## Confirmed

- Engine family/version: Unreal Engine 5.8, build label `++UE5+Release-5.8-CL-58210709`.
- Target: Windows 64-bit Shipping executable.
- Product metadata: DataCenter Tycoon; company metadata: Baqu.
- Steam integration is present via `steam_api64.dll` under the Engine Steamworks third-party runtime.
- Neural/network inference-related runtime components are present: Unreal NNE plugin directory, ONNX Runtime, and DirectML.
- Graphics/runtime dependencies include NVIDIA Aftermath and D3D12 components.

## What the dependency names do and do not prove

ONNX Runtime, DirectML, and the NNE plugin indicate that inference support is bundled. They do not by themselves prove that the game uses a particular AI model, which features invoke it, or whether inference runs locally during gameplay. Those questions require runtime observation and asset/config inspection.

Steamworks presence proves a Steam integration dependency is shipped; it does not prove multiplayer, cloud saves, achievements, or a specific online architecture.
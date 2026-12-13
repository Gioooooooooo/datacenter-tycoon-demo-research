# Embedded Unreal asset-path inventory

Extracted from the Shipping executable string inventory. Unique `/Game/DCT/` references: **36**.

These are package/object path strings embedded in the executable, not proof the asset payload was extracted or that every asset is present in the demo build. The source `.utoc/.ucas` has not yet been mounted.

## Runtime-observed load paths (separate evidence source)

The live game's startup telemetry also records these package paths as synchronously loaded assets:

- `/Game/DCT/Maps/L_MainMenu`
- `/Game/DCT/Input/IMC_Default`
- `/Game/DCT/Data/DA_DCT_BuildCatalog`

These are runtime log observations and are not included in the 36-path static executable-string count above. The playable map subsequently entered was `L_StarterDatacenter`.

## Build data assets (17)

- `/Game/DCT/Data/DA_Build_CableShelf.DA_Build_CableShelf`
- `/Game/DCT/Data/DA_Build_CableShelf_1x1.DA_Build_CableShelf_1x1`
- `/Game/DCT/Data/DA_Build_CoolingPump.DA_Build_CoolingPump`
- `/Game/DCT/Data/DA_Build_CoolingTower.DA_Build_CoolingTower`
- `/Game/DCT/Data/DA_Build_GasGenerator.DA_Build_GasGenerator`
- `/Game/DCT/Data/DA_Build_PowerCombiner.DA_Build_PowerCombiner`
- `/Game/DCT/Data/DA_Build_PowerDistributor8.DA_Build_PowerDistributor8`
- `/Game/DCT/Data/DA_Build_PowerRepeater.DA_Build_PowerRepeater`
- `/Game/DCT/Data/DA_Build_ServerRack.DA_Build_ServerRack`
- `/Game/DCT/Data/DA_Build_ServerRackT2.DA_Build_ServerRackT2`
- `/Game/DCT/Data/DA_Build_ServerRackT3.DA_Build_ServerRackT3`
- `/Game/DCT/Data/DA_Build_ServerRackT4.DA_Build_ServerRackT4`
- `/Game/DCT/Data/DA_Build_ServerRackT5.DA_Build_ServerRackT5`
- `/Game/DCT/Data/DA_Build_ServerWorkbench.DA_Build_ServerWorkbench`
- `/Game/DCT/Data/DA_Build_StorageRackS1.DA_Build_StorageRackS1`
- `/Game/DCT/Data/DA_Build_StorageRackS2.DA_Build_StorageRackS2`
- `/Game/DCT/Data/DA_Build_VendingMachine.DA_Build_VendingMachine`

## Meshes (14)

- `/Game/DCT/Art/Meshes/SM_DCT_CableClip.SM_DCT_CableClip`
- `/Game/DCT/Art/Meshes/SM_DCT_CablePlug.SM_DCT_CablePlug`
- `/Game/DCT/Art/Meshes/SM_DCT_CablePlug_HV.SM_DCT_CablePlug_HV`
- `/Game/DCT/Art/Meshes/SM_DCT_CableShelf.SM_DCT_CableShelf`
- `/Game/DCT/Art/Meshes/SM_DCT_CableSocket_Air.SM_DCT_CableSocket_Air`
- `/Game/DCT/Art/Meshes/SM_DCT_CableSocket_Cooling.SM_DCT_CableSocket_Cooling`
- `/Game/DCT/Art/Meshes/SM_DCT_CableSocket_Data.SM_DCT_CableSocket_Data`
- `/Game/DCT/Art/Meshes/SM_DCT_CableSocket_HV.SM_DCT_CableSocket_HV`
- `/Game/DCT/Art/Meshes/SM_DCT_CableSocket_MV.SM_DCT_CableSocket_MV`
- `/Game/DCT/Art/Meshes/SM_DCT_CableSocket_Power.SM_DCT_CableSocket_Power`
- `/Game/DCT/Art/Meshes/SM_DCT_ItemBatteryPack.SM_DCT_ItemBatteryPack`
- `/Game/DCT/Art/Meshes/SM_DCT_PowerCombiner.SM_DCT_PowerCombiner`
- `/Game/DCT/Art/Meshes/SM_DCT_SupplyShelf.SM_DCT_SupplyShelf`
- `/Game/DCT/Art/Meshes/SM_DCT_SvcCableCore.SM_DCT_SvcCableCore`

## Materials (1)

- `/Game/DCT/Art/Materials/MI_DCT_PP_RackCutaway.MI_DCT_PP_RackCutaway`

## Interactable Blueprints (3)

- `/Game/DCT/Interactables/BP_DCT_CoolingPump.BP_DCT_CoolingPump_C`
- `/Game/DCT/Interactables/BP_DCT_DieselGenerator.BP_DCT_DieselGenerator_C`
- `/Game/DCT/Interactables/BP_DCT_GasGenerator.BP_DCT_GasGenerator_C`

## Other (1)

- `/Game/DCT/VFX/Materials/M_DCT_CableHandle.M_DCT_CableHandle`

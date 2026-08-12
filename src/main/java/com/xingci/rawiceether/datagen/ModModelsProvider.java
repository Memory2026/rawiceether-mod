package com.xingci.rawiceether.datagen;

import com.xingci.rawiceether.block.ModBlocks;
import com.xingci.rawiceether.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelsProvider extends FabricModelProvider {
    // ========================= 自生成函数 =========================
    public ModModelsProvider(FabricPackOutput output) {
        super(output);
    }

    // ========================= 方块模型文件生成方法 =========================
    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators){
        blockModelGenerators.createTrivialCube(ModBlocks.ICE_ETHER_ORE);
        blockModelGenerators.createTrivialCube(ModBlocks.ICE_ETHER_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.RAW_ICE_ETHER_BLOCK);
    }

    // ========================= 物品模型文件生成方法 =========================
    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators){
        // ------------------------- ICE Ether 物品模型文件 -------------------------
        itemModelGenerators.generateFlatItem(ModItems.ICE_ETHER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_ICE_ETHER, ModelTemplates.FLAT_ITEM);

        // ------------------------- Cardboard 物品模型文件 -------------------------
        itemModelGenerators.generateFlatItem(ModItems.CARDBOARD, ModelTemplates.FLAT_ITEM);
    }
}

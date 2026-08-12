package com.xingci.rawiceether.datagen;

import com.xingci.rawiceether.block.ModBlocks;
import com.xingci.rawiceether.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModEnUsLangProvider extends FabricLanguageProvider {
    // ========================= 语言文件注册方法 =========================
    public ModEnUsLangProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, "en_us", registryLookup);
    }

    // ========================= 语言翻译添加方法 =========================
    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        // ========================= 物品翻译 =========================
        // ------------------------- ICE Ether 物品翻译 -------------------------
        translationBuilder.add(ModItems.ICE_ETHER, "Ice Ether");
        translationBuilder.add(ModItems.RAW_ICE_ETHER, "Raw Ice Ether");

        // ------------------------- CARDBOARD 物品翻译 -------------------------
        translationBuilder.add(ModItems.CARDBOARD, "Cardboard");

        // ========================= 方块翻译 =========================
        // ------------------------- ICE Ether 方块翻译 -------------------------
        translationBuilder.add(ModBlocks.ICE_ETHER_ORE, "Ice Ether Ore");
        translationBuilder.add(ModBlocks.ICE_ETHER_BLOCK, "Ice Ether Block");
        translationBuilder.add(ModBlocks.RAW_ICE_ETHER_BLOCK, "Raw Ice Ether Block");

        // ========================= 物品栏分类标签翻译 =========================
        translationBuilder.add("itemGroup.rawiceether", "RawIceEther Tab");
    }
}

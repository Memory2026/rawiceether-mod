package com.xingci.rawiceether.datagen;

import com.xingci.rawiceether.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModZhCnLangProvider extends FabricLanguageProvider {
    public ModZhCnLangProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, "zh_cn", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModItems.ICE_ETHER, "冰霜精华");
        translationBuilder.add(ModItems.RAW_ICE_ETHER, "极寒精粹");

        translationBuilder.add(ModItems.CARDBOARD, "硬纸板");

        translationBuilder.add("itemGroup.rawiceether", "冰灵模组物品");
    }
}

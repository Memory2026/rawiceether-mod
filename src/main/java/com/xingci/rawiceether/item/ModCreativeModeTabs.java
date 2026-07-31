package com.xingci.rawiceether.item;

import com.xingci.rawiceether.RawIceEtherMod;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {

    public static final ResourceKey<CreativeModeTab> TUTORIAL_TAB =
            ResourceKey.create(
                    BuiltInRegistries.CREATIVE_MODE_TAB.key(),
                    Identifier.fromNamespaceAndPath(RawIceEtherMod.MOD_ID, "tutorial")
            );

    public static final CreativeModeTab TUTORIAL =
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.ICE_ETHER))
                    .title(Component.translatable("itemGroup.rawiceether"))
                    .displayItems((parameters, output) -> {
                        // ICE_ETHER 物品类
                        output.accept(ModItems.ICE_ETHER);
                        output.accept(ModItems.RAW_ICE_ETHER);

                        // CARDBOARD 物品类
                        output.accept(ModItems.CARDBOARD);
                    }).build();

    public static void register() {
        RawIceEtherMod.LOGGER.info("Registering Custom Creative Mod Tab for " + RawIceEtherMod.MOD_ID);
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TUTORIAL_TAB, TUTORIAL);
    }
}

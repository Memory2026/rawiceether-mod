package com.xingci.rawiceether.item;

import com.xingci.rawiceether.RawIceEtherMod;
import com.xingci.rawiceether.block.ModBlocks;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    // ========================= 分类物品栏注册方法 =========================
    public static final ResourceKey<CreativeModeTab> RAWICEETHER_TAB =
            ResourceKey.create(
                    BuiltInRegistries.CREATIVE_MODE_TAB.key(),
                    Identifier.fromNamespaceAndPath(RawIceEtherMod.MOD_ID, "rawiceether")
            );

    // ========================= 分类物品栏添加物品方法 =========================
    public static final CreativeModeTab RAWICEETHER =
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.ICE_ETHER))
                    .title(Component.translatable("itemGroup.rawiceether"))
                    .displayItems((parameters, output) -> {
                        // ------------------------- ICE_ETHER 物品类 -------------------------
                        output.accept(ModItems.ICE_ETHER);
                        output.accept(ModItems.RAW_ICE_ETHER);

                        // ------------------------- CARDBOARD 物品类 -------------------------
                        output.accept(ModItems.CARDBOARD);

                        // ------------------------- ICE_ETHER 方块类 -------------------------
                        output.accept(ModBlocks.ICE_ETHER_ORE);
                        output.accept(ModBlocks.ICE_ETHER_BLOCK);
                        output.accept(ModBlocks.RAW_ICE_ETHER_BLOCK);
                    }).build();

    // ========================= 主类调用方法 =========================
    public static void register() {
        RawIceEtherMod.LOGGER.info("Registering Custom Creative Mod Tab for " + RawIceEtherMod.MOD_ID);
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, RAWICEETHER_TAB, RAWICEETHER);
    }
}

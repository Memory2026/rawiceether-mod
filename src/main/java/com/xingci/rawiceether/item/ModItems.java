package com.xingci.rawiceether.item;

import com.xingci.rawiceether.RawIceEtherMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {
    // ========================= 物品注册 ==========================
    // ------------------------- ICE_ETHER 物品类 -------------------------
    public static final Item ICE_ETHER = registerItem("ice_ether");
    public static final Item RAW_ICE_ETHER = registerItem("raw_ice_ether");

    // ------------------------- CARDBOARD 物品类 -------------------------
    public static final Item CARDBOARD = registerItem("material/cardboard");

    // ========================= 物品注册方法 =========================
    private static Item registerItem(final String name, final Function<Item.Properties, Item> itemFactory, final Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(RawIceEtherMod.MOD_ID, name));
        Item item = (Item)itemFactory.apply(properties.setId(key));
        if (item instanceof BlockItem blockItem) {
            blockItem.registerBlocks(Item.BY_BLOCK, item);
        }

        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    private static Item registerItem(final String name, final Function<Item.Properties, Item> itemFactory) {
        return registerItem(name, itemFactory, new Item.Properties());
    }

    private static Item registerItem(final String name) {
        return registerItem(name, Item::new, new Item.Properties());
    }

    // ========================= 主类调用方法 =========================
    public static void register() {
        RawIceEtherMod.LOGGER.info("Registering Mod Items for " + RawIceEtherMod.MOD_ID);

        // ========================= 临时的创造模式物品栏 =========================
        // CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
        //        .register(fabricCreativeModeTabOutput -> {
        //            fabricCreativeModeTabOutput.accept();
        //        });
    }
}

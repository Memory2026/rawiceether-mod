package com.xingci.rawiceether;

import com.xingci.rawiceether.block.ModBlocks;
import com.xingci.rawiceether.item.ModCreativeModeTabs;
import com.xingci.rawiceether.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RawIceEtherMod implements ModInitializer {
	public static final String MOD_ID = "rawiceether-mod";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");

		// ========================= 类结尾主类调用方法调用 =========================
		ModItems.register();
		ModBlocks.register();
		ModCreativeModeTabs.register();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}

package archives.tater.crossbowbayonet;

import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.PiercingWeapon;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class CrossbowBayonet implements ModInitializer {
	public static final String MOD_ID = "crossbowbayonet";

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final TagKey<Item> CROSSBOW_ATTACHABLE = TagKey.create(Registries.ITEM, id("crossbow_attachable"));

	public static final DataComponentType<ItemStackTemplate> CROSSBOW_ATTACHMENT = Registry.register(
			BuiltInRegistries.DATA_COMPONENT_TYPE,
			id("crossbow_attachment"),
			DataComponentType.<ItemStackTemplate>builder()
					.persistent(ItemStackTemplate.CODEC)
					.networkSynchronized(ItemStackTemplate.STREAM_CODEC)
					.cacheEncoding()
					.build()
	);

	public static final PiercingWeapon CROSSBOW_PIERCING = new PiercingWeapon(
			false,
			false,
			Optional.of(SoundEvents.SPEAR_ATTACK),
			Optional.of(SoundEvents.SPEAR_HIT)
	);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
	}
}
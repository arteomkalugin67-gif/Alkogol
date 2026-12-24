package com.alkogol;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AlkogolMod implements ModInitializer {
	public static final String MOD_ID = "alkogol";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		DrinkItems.init();
		LOGGER.info("Base mash, beer, wine and vodka are ready");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	private static Holder<Potion> register(String id, Holder<MobEffect> effect, int duration, int amplifier) {
		Potion potion = new Potion(MOD_ID + "." + id, new MobEffectInstance(effect, duration, amplifier));
		return Registry.registerForHolder(BuiltInRegistries.POTION, id(id), potion);
	}
}

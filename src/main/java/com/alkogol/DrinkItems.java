package com.alkogol;

import java.util.List;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public final class DrinkItems {
	public static final Item BASE_MASH = register("base_mash", 1, List.of());
	public static final Item BEER = register("beer", 3, List.of(
		new MobEffectInstance(MobEffects.NAUSEA, 8 * 20, 0)
	));
	public static final Item WINE = register("wine", 2, List.of(
		new MobEffectInstance(MobEffects.NAUSEA, 12 * 20, 0),
		new MobEffectInstance(MobEffects.WEAKNESS, 15 * 20, 0)
	));
	public static final Item VODKA = register("vodka", 0, List.of(
		new MobEffectInstance(MobEffects.NAUSEA, 20 * 20, 0),
		new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20 * 20, 0),
		new MobEffectInstance(MobEffects.BLINDNESS, 3 * 20, 0)
	));
	public static final Item CIDER = register("cider", 2, List.of(
		new MobEffectInstance(MobEffects.NAUSEA, 5 * 20, 0)
	));
	public static final Item MEAD = register("mead", 2, List.of(
		new MobEffectInstance(MobEffects.NAUSEA, 6 * 20, 0)
	));
	public static final Item RUM = register("rum", 0, List.of(
		new MobEffectInstance(MobEffects.NAUSEA, 12 * 20, 0),
		new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 8 * 20, 0)
	));
	public static final Item WHISKEY = register("whiskey", 0, List.of(
		new MobEffectInstance(MobEffects.NAUSEA, 16 * 20, 0),
		new MobEffectInstance(MobEffects.WEAKNESS, 10 * 20, 0)
	));

	private DrinkItems() {}

	public static void init() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(entries -> {
			entries.accept(BASE_MASH);
			entries.accept(BEER);
			entries.accept(WINE);
			entries.accept(VODKA);
			entries.accept(CIDER);
			entries.accept(MEAD);
			entries.accept(RUM);
			entries.accept(WHISKEY);
		});
	}

	private static Item register(String path, int nutrition, List<MobEffectInstance> effects) {
		Item.Properties properties = new Item.Properties()
			.setId(ResourceKey.create(Registries.ITEM, AlkogolMod.id(path)))
			.stacksTo(1)
			.component(DataComponents.USE_REMAINDER, new UseRemainder(new ItemStackTemplate(Items.GLASS_BOTTLE)));

		if (nutrition > 0) {
			properties = properties.component(
				DataComponents.FOOD,
				new FoodProperties.Builder()
					.nutrition(nutrition)
					.saturationModifier(0.2F)
					.alwaysEdible()
					.build()
			);
		}

		var consumable = Consumables.defaultDrink();
		if (!effects.isEmpty()) {
			consumable = consumable.onConsume(new ApplyStatusEffectsConsumeEffect(effects));
		}
		properties = properties.component(DataComponents.CONSUMABLE, consumable.build());

		return Registry.register(BuiltInRegistries.ITEM, AlkogolMod.id(path), new Item(properties));
	}
}


package net.mcreator.drifter.item;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.item.RecordItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;

public class ShatteredTimeItem extends RecordItem {
	public ShatteredTimeItem() {
		super(12, () -> ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("drifter:shattered_cry")), new Item.Properties().stacksTo(1).rarity(Rarity.COMMON), 2500);
	}
}

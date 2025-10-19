
package net.mcreator.drifter.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class PrismDustItem extends Item {
	public PrismDustItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}

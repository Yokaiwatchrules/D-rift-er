
package net.mcreator.drifter.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class ShatterShardsItem extends Item {
	public ShatterShardsItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}

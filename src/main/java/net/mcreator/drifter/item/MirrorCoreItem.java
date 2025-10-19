
package net.mcreator.drifter.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class MirrorCoreItem extends Item {
	public MirrorCoreItem() {
		super(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC));
	}
}

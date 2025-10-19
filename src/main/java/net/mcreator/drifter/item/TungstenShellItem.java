
package net.mcreator.drifter.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class TungstenShellItem extends Item {
	public TungstenShellItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}

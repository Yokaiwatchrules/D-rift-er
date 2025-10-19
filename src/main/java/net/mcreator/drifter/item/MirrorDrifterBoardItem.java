
package net.mcreator.drifter.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class MirrorDrifterBoardItem extends Item {
	public MirrorDrifterBoardItem() {
		super(new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
	}
}

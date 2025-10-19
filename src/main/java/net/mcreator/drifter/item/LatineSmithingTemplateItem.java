
package net.mcreator.drifter.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class LatineSmithingTemplateItem extends Item {
	public LatineSmithingTemplateItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.RARE));
	}
}

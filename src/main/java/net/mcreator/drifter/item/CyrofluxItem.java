
package net.mcreator.drifter.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.drifter.init.DrifterModFluids;

public class CyrofluxItem extends BucketItem {
	public CyrofluxItem() {
		super(DrifterModFluids.CYROFLUX, new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1).rarity(Rarity.UNCOMMON));
	}
}

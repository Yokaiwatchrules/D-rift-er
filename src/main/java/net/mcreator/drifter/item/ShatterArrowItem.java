package net.mcreator.drifter.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;

import net.mcreator.drifter.entity.ShatterArrowwEntity;
import net.mcreator.drifter.init.DrifterModEntities;

public class ShatterArrowItem extends ArrowItem {  
    public ShatterArrowItem() {
        super(new Item.Properties()
                .stacksTo(64)
                .rarity(Rarity.COMMON));
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack stack, LivingEntity shooter) {
        return new ShatterArrowwEntity(DrifterModEntities.SHATTER_ARROWW.get(), shooter, level);
    }
}


package com.pianist_wb.wintrybeasts.entity.projectile;

import com.pianist_wb.wintrybeasts.registry.EntityTypeRegistry;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.level.Level;

public class ArcingFireworkEntity extends FireworkRocketEntity {
	public static final ItemStack FIREWORK_TEMPLATE = Items.FIREWORK_ROCKET.getDefaultInstance();
	
	public ArcingFireworkEntity(EntityType<? extends ArcingFireworkEntity> type, Level level) {
		super(type, level);
	}
	
	public ArcingFireworkEntity(Level level, double x, double y, double z) {
        super(EntityTypeRegistry.ARCING_FIREWORK.get(), level);
        this.life = 0;
        this.setPos(x, y, z);
        this.entityData.set(DATA_ID_FIREWORKS_ITEM, FIREWORK_TEMPLATE.copy());
        int flightCount = 3;
        Fireworks fireworks = FIREWORK_TEMPLATE.get(DataComponents.FIREWORKS);
        if (fireworks != null) {
            flightCount += fireworks.flightDuration();
        }

        this.lifetime = 10 * flightCount + this.random.nextInt(6) + this.random.nextInt(7);
	}
	
    @Override
    public void tick() {
    	super.tick();
    	this.setDeltaMovement(this.getDeltaMovement().add(0D, -0.02D, 0D));
    }
    
    @Override
    public boolean isShotAtAngle() {
    	return true;
    }
}

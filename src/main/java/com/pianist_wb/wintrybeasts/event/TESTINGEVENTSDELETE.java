package com.pianist_wb.wintrybeasts.event;

import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.entity.projectile.ArcingFireworkEntity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = WintryBeasts.MODID)
public class TESTINGEVENTSDELETE {
	// Testing
	@SubscribeEvent
	public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
		if(!event.getLevel().isClientSide() && event.getItemStack().is(Items.STICK)) {
            ItemStack itemStack = event.getItemStack();
            Projectile arcingFirework = Projectile.spawnProjectile(
                new ArcingFireworkEntity(
                    event.getLevel(),
                    event.getEntity().getX(),
                    event.getEntity().getEyeY(),
                    event.getEntity().getZ()
                ),
                (ServerLevel) event.getLevel(),
                itemStack
            );
            
           arcingFirework.setOwner(event.getEntity());
           arcingFirework.shootFromRotation(event.getEntity(), -45f, event.getEntity().getYRot(), 0, 0.7F, 0);
		}
	}
}

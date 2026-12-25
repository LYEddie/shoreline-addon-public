package me.lyeddie.addon.mixin.impl;

import me.lyeddie.addon.events.FireworkVelocityEvent;
import me.lyeddie.addon.util.Globals;
import meteordevelopment.meteorclient.MeteorClient;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FireworkRocketEntity.class)
public class MixinFireworkRocketEntity implements Globals {

    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;addDeltaMovement(DDD)V"))
    private void hookAddVelocity(LivingEntity entity, double x, double y, double z, Operation<Void> original) {
        if (entity instanceof LocalPlayer) {
            FireworkVelocityEvent fireworkVelocityEvent = new FireworkVelocityEvent();
            MeteorClient.EVENT_BUS.post(fireworkVelocityEvent);
            if (fireworkVelocityEvent.isCancelled()) return;
        }
        original.call(entity, x, y, z);
    }
}


package archives.tater.crossbowbayonet.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.effects.ApplyEntityImpulse;
import net.minecraft.world.phys.Vec3;

@Mixin(ApplyEntityImpulse.class)
public class ApplyEntityImpulseMixin {
    @Inject(
            method = "apply",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;addDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V")
    )
    private void resetFalling(ServerLevel serverLevel, int enchantmentLevel, EnchantedItemInUse item, Entity entity, Vec3 position, CallbackInfo ci) {
        if (entity.getDeltaMovement().y < 0) {
            entity.resetFallDistance();
            entity.setDeltaMovement(entity.getDeltaMovement().multiply(1, 0, 0));
        }
    }
}

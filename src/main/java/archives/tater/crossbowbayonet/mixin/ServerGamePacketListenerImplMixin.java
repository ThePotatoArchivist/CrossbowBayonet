package archives.tater.crossbowbayonet.mixin;

import archives.tater.crossbowbayonet.CrossbowBayonet;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.PiercingWeapon;

@Mixin(ServerGamePacketListenerImpl.class)
public class ServerGamePacketListenerImplMixin {
    @WrapOperation(
            method = "handlePlayerAction",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;get(Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;")
    )
    private Object piercingCrossbowMelee(ItemStack instance, DataComponentType<PiercingWeapon> dataComponentType, Operation<Object> original) {
        var result = original.call(instance, dataComponentType);
        if (result != null) return result;
        if (instance.has(CrossbowBayonet.CROSSBOW_ATTACHMENT)) return CrossbowBayonet.CROSSBOW_PIERCING;
        return null;
    }

    @WrapOperation(
            method = "handleAttack",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;has(Lnet/minecraft/core/component/DataComponentType;)Z")
    )
    private boolean piercingCrossbowMelee2(ItemStack instance, DataComponentType<PiercingWeapon> dataComponentType, Operation<Boolean> original) {
        return original.call(instance, dataComponentType) || instance.has(CrossbowBayonet.CROSSBOW_ATTACHMENT);
    }
}

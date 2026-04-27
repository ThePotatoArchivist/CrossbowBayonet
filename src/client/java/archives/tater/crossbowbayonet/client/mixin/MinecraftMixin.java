package archives.tater.crossbowbayonet.client.mixin;

import archives.tater.crossbowbayonet.CrossbowBayonet;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.PiercingWeapon;

@Mixin(Minecraft.class)
public class MinecraftMixin {
	@WrapOperation(
			method = "startAttack",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;get(Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;")
	)
	private Object piercingCrossbowMelee(ItemStack instance, DataComponentType<PiercingWeapon> dataComponentType, Operation<Object> original) {
		var result = original.call(instance, dataComponentType);
		if (result != null) return result;
		if (instance.has(CrossbowBayonet.CROSSBOW_ATTACHMENT)) return CrossbowBayonet.CROSSBOW_PIERCING;
		return null;
	}
}
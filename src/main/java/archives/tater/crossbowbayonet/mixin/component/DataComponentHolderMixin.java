package archives.tater.crossbowbayonet.mixin.component;

import archives.tater.crossbowbayonet.ComponentProviders;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentType;

@Mixin(DataComponentHolder.class)
public interface DataComponentHolderMixin extends DataComponentGetter {
    @WrapMethod(
            method = "get"
    )
    private <T> T useProvider(DataComponentType<? extends T> type, Operation<T> original) {
        var result = original.call(type);
        if (result != null) return result;
        return ComponentProviders.getProvided(this, type);
    }
}

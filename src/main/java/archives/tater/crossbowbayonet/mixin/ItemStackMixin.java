package archives.tater.crossbowbayonet.mixin;

import archives.tater.crossbowbayonet.CrossbowBayonet;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.TooltipDisplay;

import org.apache.commons.lang3.function.TriConsumer;
import org.jspecify.annotations.Nullable;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin implements DataComponentHolder {
    @Inject(
            method = "forEachModifier(Lnet/minecraft/world/entity/EquipmentSlotGroup;Lorg/apache/commons/lang3/function/TriConsumer;)V",
            at = @At("HEAD")
    )
    private void attachmentModifiers(EquipmentSlotGroup slot, TriConsumer<Holder<Attribute>, AttributeModifier, ItemAttributeModifiers.Display> consumer, CallbackInfo ci) {
        var attachment = get(CrossbowBayonet.CROSSBOW_ATTACHMENT);
        if (attachment == null) return;
        attachment.create().forEachModifier(slot, consumer);
    }

    @Inject(
            method = "forEachModifier(Lnet/minecraft/world/entity/EquipmentSlot;Ljava/util/function/BiConsumer;)V",
            at = @At("HEAD")
    )
    private void attachmentModifiers(EquipmentSlot slot, BiConsumer<Holder<Attribute>, AttributeModifier> consumer, CallbackInfo ci) {
        var attachment = get(CrossbowBayonet.CROSSBOW_ATTACHMENT);
        if (attachment == null) return;
        attachment.create().forEachModifier(slot, consumer);
    }

    @Definition(id = "addToTooltip", method = "Lnet/minecraft/world/item/ItemStack;addToTooltip(Lnet/minecraft/core/component/DataComponentType;Lnet/minecraft/world/item/Item$TooltipContext;Lnet/minecraft/world/item/component/TooltipDisplay;Ljava/util/function/Consumer;Lnet/minecraft/world/item/TooltipFlag;)V")
    @Definition(id = "CHARGED_PROJECTILES", field = "Lnet/minecraft/core/component/DataComponents;CHARGED_PROJECTILES:Lnet/minecraft/core/component/DataComponentType;")
    @Expression("?.addToTooltip(CHARGED_PROJECTILES, ?, ?, ?, ?)")
    @Inject(
            method = "addDetailsToTooltip",
            at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = At.Shift.AFTER)
    )
    private void attachmentTooltip(Item.TooltipContext context, TooltipDisplay display, @Nullable Player player, TooltipFlag tooltipFlag, Consumer<Component> builder, CallbackInfo ci) {
        var crossbowAttachment = get(CrossbowBayonet.CROSSBOW_ATTACHMENT);
        if (crossbowAttachment == null) return;
        builder.accept(Component.translatable("item.crossbowbayonet.crossbow.attachment", crossbowAttachment.create().getDisplayName()));
    }
}

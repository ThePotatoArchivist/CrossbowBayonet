package archives.tater.crossbowbayonet.mixin;

import archives.tater.crossbowbayonet.CrossbowBayonet;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;

import static java.util.Objects.requireNonNull;

@Mixin(Item.class)
public class ItemMixin {
	@WrapMethod(
			method = "overrideOtherStackedOnMe"
	)
	private boolean attachToCrossbow(ItemStack self, ItemStack other, Slot slot, ClickAction clickAction, Player player, SlotAccess carriedItem, Operation<Boolean> original) {
		if (!self.is(ConventionalItemTags.CROSSBOW_TOOLS)) return original.call(self, other, slot, clickAction, player, carriedItem);

		if (self.has(CrossbowBayonet.CROSSBOW_ATTACHMENT)) {
			if (other.isEmpty() && clickAction == ClickAction.SECONDARY) {
				carriedItem.set(requireNonNull(self.remove(CrossbowBayonet.CROSSBOW_ATTACHMENT)).create());
				return true;
			}
		} else {
			if (other.is(CrossbowBayonet.CROSSBOW_ATTACHABLE) && clickAction == ClickAction.PRIMARY) {
				self.set(CrossbowBayonet.CROSSBOW_ATTACHMENT, ItemStackTemplate.fromNonEmptyStack(other));
				carriedItem.set(ItemStack.EMPTY);
				return true;
			}
		}

		return original.call(self, other, slot, clickAction, player, carriedItem);
	}
}
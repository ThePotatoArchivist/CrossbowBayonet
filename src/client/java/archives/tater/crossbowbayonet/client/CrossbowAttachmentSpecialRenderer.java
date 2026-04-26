package archives.tater.crossbowbayonet.client;

import archives.tater.crossbowbayonet.CrossbowBayonet;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;

import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class CrossbowAttachmentSpecialRenderer implements SpecialModelRenderer<ItemStackTemplate> {
    private final ItemModelResolver itemModelResolver;

    public CrossbowAttachmentSpecialRenderer(ItemModelResolver itemModelResolver) {
        this.itemModelResolver = itemModelResolver;
    }

    @Override
    public void submit(@Nullable ItemStackTemplate argument, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {
        if (argument == null) return;
        var state = new ItemStackRenderState();
        itemModelResolver.updateForTopItem(state, argument.create(), ItemDisplayContext.NONE, null, null, 0);
        state.submit(poseStack, submitNodeCollector, lightCoords, overlayCoords, outlineColor);
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {

    }

    @Override
    public @Nullable ItemStackTemplate extractArgument(ItemStack stack) {
        return stack.get(CrossbowBayonet.CROSSBOW_ATTACHMENT);
    }

    record Unbaked() implements SpecialModelRenderer.Unbaked<ItemStackTemplate> {
        @Override
        public SpecialModelRenderer<ItemStackTemplate> bake(BakingContext context) {
            return new CrossbowAttachmentSpecialRenderer(Minecraft.getInstance().getItemModelResolver());
        }

        @Override
        public MapCodec<? extends SpecialModelRenderer.Unbaked<ItemStackTemplate>> type() {
            return CODEC;
        }

        public static final MapCodec<Unbaked> CODEC = MapCodec.unit(new Unbaked());
    }
}

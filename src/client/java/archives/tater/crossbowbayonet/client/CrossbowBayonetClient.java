package archives.tater.crossbowbayonet.client;

import archives.tater.crossbowbayonet.CrossbowBayonet;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelModifier;

import com.mojang.math.Transformation;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.Items;

import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.Set;
import java.util.stream.Collectors;

import static net.minecraft.client.data.models.model.ItemModelUtils.*;
import static net.minecraft.client.data.models.model.ModelLocationUtils.getModelLocation;
import static net.minecraft.util.Mth.HALF_PI;

public class CrossbowBayonetClient implements ClientModInitializer {
	private static final Set<Identifier> CROSSBOWS = BuiltInRegistries.ITEM.keySet().stream()
			.filter(id -> id.getPath().contains("crossbow"))
			.collect(Collectors.toSet());

	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		SpecialModelRenderers.ID_MAPPER.put(CrossbowBayonet.id("crossbow_attachment"), CrossbowAttachmentSpecialRenderer.Unbaked.CODEC);

		ItemTooltipCallback.EVENT.register((stack, tooltipContext, tooltipFlag, lines) -> {
		});

		ModelLoadingPlugin.register(pluginContext -> {
			pluginContext.modifyItemModelBeforeBake().register(ModelModifier.WRAP_PHASE, (model, context) -> {
				if (!CROSSBOWS.contains(context.itemId())) return model;
				return composite(
						model,
						select(
								new DisplayContext(),
								attachmentSpecialRenderer(new Transformation(
										new Vector3f(0f, 1f, 0.5f - 1.5f / 16),
										null,
										null,
										new Quaternionf()
												.rotateAxis(-HALF_PI, -1, 1, 0)
												.rotateZ(HALF_PI)
								)),
								when(ItemDisplayContext.GUI, attachmentSpecialRenderer(new Transformation(
										new Vector3f(0.5f, 0.5f, 0.5f - 1f /16),
										null,
										null,
										new Quaternionf().rotationZ(HALF_PI)
								)))
						)
				);
			});
		});
	}

	private static ItemModel.Unbaked attachmentSpecialRenderer(Transformation transformation) {
		return specialModel(
				getModelLocation(Items.CROSSBOW),
				transformation,
				new CrossbowAttachmentSpecialRenderer.Unbaked()
		);
	}
}
package dev.twincore.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.twincore.TwinCore;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.AbstractBoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.BoatRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Unit;

public final class MapleBoatRenderer extends AbstractBoatRenderer {
    private final BoatModel hull;
    private final Model<Unit> waterMask;

    public MapleBoatRenderer(EntityRendererProvider.Context context, boolean chest) {
        super(context, TwinCore.id("textures/entity/" + (chest ? "chest_boat" : "boat") + "/maple.png"));
        hull = new BoatModel(context.bakeLayer(chest ? ModelLayers.BIRCH_CHEST_BOAT : ModelLayers.BIRCH_BOAT));
        waterMask = new Model.Simple(context.bakeLayer(ModelLayers.BOAT_WATER_PATCH), texture -> RenderTypes.waterMask());
    }

    @Override
    protected BoatModel model() {
        return hull;
    }

    @Override
    protected void submitTypeAdditions(BoatRenderState state, PoseStack poses, SubmitNodeCollector output, int light) {
        if (!state.isUnderWater) {
            output.submitModel(waterMask, Unit.INSTANCE, poses, texture, light, OverlayTexture.NO_OVERLAY, state.outlineColor);
        }
    }
}

package dev.betterinvis.mixin;

import dev.betterinvis.InvisConfig;
import dev.betterinvis.LayerParts;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** While the ghost is drawn (tint alpha below 255), draw the skin layers with their own opacity. */
@Mixin(ModelPart.class)
public class ModelPartMixin {
    @ModifyVariable(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V",
        at = @At("HEAD"), argsOnly = true, ordinal = 2, require = 0)
    private int betterinvis$layerAlpha(int color) {
        int a = color >>> 24;
        if (a == 0 || a >= 255 || !LayerParts.SET.contains((ModelPart) (Object) this)) return color;
        int na = Math.round(255f * InvisConfig.INSTANCE.layerOpacity / 100f);
        return (na << 24) | (color & 0xFFFFFF);
    }
}

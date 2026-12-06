package dev.betterinvis.mixin;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * The ghost is normally drawn with the "item entity translucent cull" render type, which hides the
 * outer skin layers (hat / jacket / sleeves / pants). The plain entity-translucent type keeps them.
 */
@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {
    @Redirect(method = "getRenderType",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;itemEntityTranslucentCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"),
        require = 0)
    private RenderType betterinvis$layers(Identifier texture) {
        return RenderTypes.entityTranslucent(texture);
    }
}

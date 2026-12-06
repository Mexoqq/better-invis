package dev.betterinvis.mixin;

import dev.betterinvis.InvisConfig;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/** Vanilla draws the invisible ghost with the tint 0x26FFFFFF (15 % opacity). Make that adjustable. */
@Mixin(LivingEntityRenderer.class)
public class GhostAlphaMixin {
    @ModifyConstant(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        constant = @Constant(intValue = 654311423), require = 0)
    private int betterinvis$alpha(int original) {
        int a = Math.round(255f * InvisConfig.INSTANCE.opacity / 100f);
        return (a << 24) | 0xFFFFFF;
    }
}

package dev.betterinvis.mixin;

import dev.betterinvis.LayerParts;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerModel.class)
public class PlayerModelMixin {
    @Inject(method = "<init>", at = @At("RETURN"), require = 0)
    private void betterinvis$remember(ModelPart root, boolean slim, CallbackInfo ci) {
        PlayerModel m = (PlayerModel) (Object) this;
        LayerParts.SET.add(m.hat);
        LayerParts.SET.add(m.jacket);
        LayerParts.SET.add(m.leftSleeve);
        LayerParts.SET.add(m.rightSleeve);
        LayerParts.SET.add(m.leftPants);
        LayerParts.SET.add(m.rightPants);
    }
}

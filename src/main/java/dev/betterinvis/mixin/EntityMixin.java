package dev.betterinvis.mixin;

import dev.betterinvis.InvisConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Vanilla already draws invisible players faintly for spectators/teammates; we make that apply to everyone. */
@Mixin(Entity.class)
public class EntityMixin {
    @Inject(method = "isInvisibleTo", at = @At("HEAD"), cancellable = true)
    private void betterinvis$ghost(Player viewer, CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof Player p)) return;
        boolean self = p == Minecraft.getInstance().player;
        if (self ? InvisConfig.INSTANCE.showMyself : InvisConfig.INSTANCE.showOthers) cir.setReturnValue(false);
    }
}

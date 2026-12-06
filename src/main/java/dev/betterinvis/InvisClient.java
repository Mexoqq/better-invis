package dev.betterinvis;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class InvisClient implements ClientModInitializer {
    private static boolean open = false;
    @Override
    public void onInitializeClient() {
        InvisConfig.load();
        ClientTickEvents.END_CLIENT_TICK.register(mc -> { if (open) { open = false; mc.setScreen(new InvisScreen(null)); } });
        ClientCommandRegistrationCallback.EVENT.register((d, r) ->
            d.register(ClientCommandManager.literal("invis").executes(c -> { open = true; return 1; })));
    }
}

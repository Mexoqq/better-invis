package dev.betterinvis;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;

public class InvisScreen extends Screen {
    private final Screen parent;
    private Button me, others;
    public InvisScreen(Screen parent) { super(Component.literal("Better Invis")); this.parent = parent; }

    @Override
    protected void init() {
        int cx = this.width / 2, y = this.height / 2 - 40;
        me = addRenderableWidget(Button.builder(Component.literal(""), b -> { InvisConfig.INSTANCE.showMyself = !InvisConfig.INSTANCE.showMyself; refresh(); }).bounds(cx - 110, y, 220, 20).build());
        others = addRenderableWidget(Button.builder(Component.literal(""), b -> { InvisConfig.INSTANCE.showOthers = !InvisConfig.INSTANCE.showOthers; refresh(); }).bounds(cx - 110, y + 26, 220, 20).build());
        addRenderableWidget(new AbstractSliderButton(cx - 110, y + 52, 220, 20, Component.empty(), (InvisConfig.INSTANCE.opacity - 5) / 95.0) {
            { updateMessage(); }
            @Override protected void updateMessage() { setMessage(Component.literal("Ghost opacity: " + (5 + (int) Math.round(this.value * 95)) + "%")); }
            @Override protected void applyValue() { InvisConfig.INSTANCE.opacity = 5 + (int) Math.round(this.value * 95); }
        });
        addRenderableWidget(new AbstractSliderButton(cx - 110, y + 78, 220, 20, Component.empty(), (InvisConfig.INSTANCE.layerOpacity - 5) / 95.0) {
            { updateMessage(); }
            @Override protected void updateMessage() { setMessage(Component.literal("Skin layers opacity: " + (5 + (int) Math.round(this.value * 95)) + "%")); }
            @Override protected void applyValue() { InvisConfig.INSTANCE.layerOpacity = 5 + (int) Math.round(this.value * 95); }
        });
        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose()).bounds(cx - 110, y + 104, 220, 20).build());
        refresh();
    }
    private void refresh() {
        me.setMessage(Component.literal("Ghost of myself when invisible: " + (InvisConfig.INSTANCE.showMyself ? "ON" : "OFF")));
        others.setMessage(Component.literal("Ghost of other invisible players: " + (InvisConfig.INSTANCE.showOthers ? "ON" : "OFF")));
    }
    @Override public void onClose() { InvisConfig.save(); this.minecraft.setScreen(parent); }
    @Override
    public void render(GuiGraphics g, int mx, int my, float d) {
        super.render(g, mx, my, d);
        if (this.minecraft != null && this.minecraft.player != null) {
            int px = this.width / 2 + 130;
            InventoryScreen.renderEntityInInventoryFollowsMouse(g, px, this.height / 2 - 70, px + 90, this.height / 2 + 50, 45, 0.0625f, mx, my, this.minecraft.player);
            g.drawCenteredString(this.font, "Preview", px + 45, this.height / 2 + 56, 0xFFA0A0A0);
        }
        g.drawCenteredString(this.font, this.title, this.width / 2, this.height / 2 - 66, 0xFFFFFFFF);
        g.drawCenteredString(this.font, "Shows your skin as a faint see-through ghost (third person / F5)", this.width / 2, this.height / 2 + 92, 0xFFA0A0A0);
    }
}

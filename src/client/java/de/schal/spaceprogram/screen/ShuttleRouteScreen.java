package de.schal.spaceprogram.screen;

import de.schal.spaceprogram.network.ShuttleRoutePayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class ShuttleRouteScreen extends Screen {
    private final int shuttleEntityId;

    public ShuttleRouteScreen(int shuttleEntityId) {
        super(Text.literal("Schal Shuttle | Flugziel"));
        this.shuttleEntityId = shuttleEntityId;
    }

    @Override
    protected void init() {
        int panelWidth = 240;
        int left = (this.width - panelWidth) / 2;
        int top = this.height / 2 - 48;
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Zum Mond fliegen"), button -> {
            ClientPlayNetworking.send(new ShuttleRoutePayload(shuttleEntityId, "moon"));
            if (this.client != null) this.client.setScreen(null);
        }).dimensions(left + 20, top + 30, 200, 24).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Zur Raumstation fliegen"), button -> {
            ClientPlayNetworking.send(new ShuttleRoutePayload(shuttleEntityId, "station"));
            if (this.client != null) this.client.setScreen(null);
        }).dimensions(left + 20, top + 62, 200, 24).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int left = (this.width - 240) / 2;
        int top = this.height / 2 - 48;
        context.fill(left, top, left + 240, top + 104, 0xEE101B28);
        context.fill(left, top, left + 240, top + 2, 0xFF20C8D8);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title,
                this.width / 2, top + 12, 0xFFFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}

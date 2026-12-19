package de.schal.spaceprogram.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public final class JobTerminalScreen extends HandledScreen<JobTerminalScreenHandler> {
    public JobTerminalScreen(JobTerminalScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 256;
        this.backgroundHeight = 190;
    }

    @Override
    protected void init() {
        super.init();
        int left = (width - backgroundWidth) / 2;
        int top = (height - backgroundHeight) / 2;
        addButton(left + 12, top + 38, 112, "screen.schal_space_program.cargo", 0);
        addButton(left + 132, top + 38, 112, "screen.schal_space_program.mechanic", 1);
        addButton(left + 12, top + 64, 112, "screen.schal_space_program.bounty", 2);
        addButton(left + 132, top + 64, 112, "screen.schal_space_program.medic", 3);
        addButton(left + 12, top + 112, 232, "screen.schal_space_program.cargo_order", 4);
    }

    private void addButton(int x, int y, int buttonWidth, String key, int id) {
        addDrawableChild(ButtonWidget.builder(Text.translatable(key), button -> {
            if (client != null && client.interactionManager != null) {
                client.interactionManager.clickButton(handler.syncId, id);
            }
        }).dimensions(x, y, buttonWidth, 20).build());
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int left = (width - backgroundWidth) / 2;
        int top = (height - backgroundHeight) / 2;
        context.fill(left, top, left + backgroundWidth, top + backgroundHeight, 0xEE101B28);
        context.fill(left, top, left + backgroundWidth, top + 2, 0xFF20C8D8);
        context.fill(left, top + backgroundHeight - 2, left + backgroundWidth, top + backgroundHeight, 0xFF20C8D8);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        int center = width / 2;
        int top = (height - backgroundHeight) / 2;
        context.drawCenteredTextWithShadow(textRenderer,
                Text.translatable("screen.schal_space_program.title"), center, top + 12, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.translatable("screen.schal_space_program.instructions"), center, top + 91, 0xB8DDE5);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }
}

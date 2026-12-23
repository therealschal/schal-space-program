package de.schal.spaceprogram.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public final class HomeLaptopScreen extends HandledScreen<HomeLaptopScreenHandler> {
    private static final int STARTUP_TICKS = 50;
    private int startupTicks;

    public HomeLaptopScreen(HomeLaptopScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 286;
        this.backgroundHeight = 190;
    }

    @Override
    public void tick() {
        super.tick();
        if (startupTicks < STARTUP_TICKS) {
            startupTicks++;
        }
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int left = (width - backgroundWidth) / 2;
        int top = (height - backgroundHeight) / 2;

        if (startupTicks < STARTUP_TICKS) {
            drawStartupScreen(context, left, top);
            return;
        }

        context.fill(left, top, left + backgroundWidth, top + backgroundHeight, 0xFF101923);
        context.fill(left, top, left + backgroundWidth, top + 3, 0xFF20C8D8);
        context.fill(left, top + 25, left + backgroundWidth, top + 26, 0xFF35515D);
        context.fill(left + 12, top + 39, left + 274, top + 177, 0xFF172936);

        // Static desktop tiles are visual placeholders until the app system is implemented.
        drawTile(context, left + 25, top + 53, Text.translatable("screen.schal_space_program.laptop_files"));
        drawTile(context, left + 91, top + 53, Text.translatable("screen.schal_space_program.laptop_settings"));
        drawTile(context, left + 157, top + 53, Text.translatable("screen.schal_space_program.laptop_browser"));
        drawTile(context, left + 223, top + 53, Text.translatable("screen.schal_space_program.laptop_shop"));
        context.fill(left + 18, top + 160, left + 268, top + 173, 0xFF0B151D);
    }

    private void drawStartupScreen(DrawContext context, int left, int top) {
        // Light-blue SchalOS boot background.
        context.fill(left, top, left + backgroundWidth, top + backgroundHeight, 0xFF91D8F2);

        int centerX = left + backgroundWidth / 2;
        int logoY = top + 70;

        // A blue-and-white scarf ribbon wraps around the SchalOS wordmark.
        context.fill(centerX - 76, logoY - 12, centerX + 72, logoY - 5, 0xFF1679C5);
        context.fill(centerX - 76, logoY - 5, centerX - 68, logoY + 38, 0xFF1679C5);
        context.fill(centerX + 64, logoY - 5, centerX + 72, logoY + 25, 0xFF1679C5);
        context.fill(centerX + 64, logoY + 19, centerX + 82, logoY + 25, 0xFF1679C5);
        context.fill(centerX + 76, logoY + 23, centerX + 82, logoY + 48, 0xFF1679C5);

        context.fill(centerX - 76, logoY - 10, centerX - 62, logoY - 7, 0xFFFFFFFF);
        context.fill(centerX - 76, logoY + 4, centerX - 68, logoY + 8, 0xFFFFFFFF);
        context.fill(centerX + 64, logoY + 5, centerX + 72, logoY + 9, 0xFFFFFFFF);
        context.fill(centerX + 76, logoY + 31, centerX + 82, logoY + 35, 0xFFFFFFFF);

        Text logo = Text.literal("SchalOS");
        context.drawText(textRenderer, logo, centerX - textRenderer.getWidth(logo) / 2,
                logoY + 5, 0xFFFFFFFF, true);

        Text status = Text.translatable("screen.schal_space_program.laptop_starting");
        context.drawText(textRenderer, status, centerX - textRenderer.getWidth(status) / 2,
                top + 139, 0xFFFFFFFF, false);
        context.fill(centerX - 55, top + 158, centerX + 55, top + 160, 0xFF6CB8D8);
        int progress = Math.min(110, startupTicks * 110 / STARTUP_TICKS);
        context.fill(centerX - 55, top + 158, centerX - 55 + progress, top + 160, 0xFF1679C5);
    }

    private void drawTile(DrawContext context, int x, int y, Text label) {
        context.fill(x, y, x + 48, y + 48, 0xFF294653);
        context.fill(x + 13, y + 7, x + 35, y + 27, 0xFF20C8D8);
        context.fill(x + 8, y + 31, x + 40, y + 33, 0xFF9BCBD3);
        int labelWidth = textRenderer.getWidth(label);
        int labelX = x + (48 - labelWidth) / 2;
        context.drawText(textRenderer, label, labelX, y + 37, 0xFFFFFFFF, false);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        if (startupTicks < STARTUP_TICKS) {
            return;
        }

        int left = (width - backgroundWidth) / 2;
        int top = (height - backgroundHeight) / 2;
        context.drawText(textRenderer, Text.literal("SchalOS"), left + 12, top + 9, 0xFFFFFF, false);
        context.drawText(textRenderer, Text.translatable("screen.schal_space_program.laptop_offline"),
                left + 18, top + 145, 0xA8D9DF, false);
        context.drawText(textRenderer, Text.translatable("screen.schal_space_program.laptop_desktop"),
                left + 18, top + 29, 0xFFFFFF, false);
    }
}

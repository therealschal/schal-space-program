package de.schal.spaceprogram.screen;

import de.schal.spaceprogram.data.SchalGameRules;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public final class HomeLaptopScreen extends HandledScreen<HomeLaptopScreenHandler> {
    private static final int STARTUP_TICKS = 50;
    private enum Stage { STARTUP, REGISTER, LOGIN, DESKTOP, MUSIC, SETTINGS, NETWORK }

    private Stage stage = Stage.STARTUP;
    private int startupTicks;
    private TextFieldWidget usernameField;
    private TextFieldWidget passwordField;
    private TextFieldWidget repeatPasswordField;
    private String createdUsername = "";
    private String createdPassword = "";
    private String notice = "";
    private int selectedTrack = 0;
    private boolean musicPlaying = false;
    private boolean wifiEnabled = true;
    private boolean mobileDataEnabled = false;

    public HomeLaptopScreen(HomeLaptopScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 286;
        this.backgroundHeight = 190;
    }

    @Override
    protected void init() {
        super.init();
        clearChildren();
        if (stage == Stage.REGISTER) {
            addAccountFields(true);
        } else if (stage == Stage.LOGIN) {
            addAccountFields(false);
        } else if (stage == Stage.DESKTOP) {
            int desktopLeft = (width - backgroundWidth) / 2;
            int desktopTop = (height - backgroundHeight) / 2;
            addDrawableChild(ButtonWidget.builder(Text.literal("⚙"),
                    button -> { stage = Stage.SETTINGS; notice = ""; init(); })
                    .dimensions(desktopLeft + 91, desktopTop + 53, 48, 48).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("♫"),
                    button -> { stage = Stage.MUSIC; notice = ""; init(); })
                    .dimensions(width / 2 - 24, desktopTop + 101, 48, 48).build());
            addDrawableChild(ButtonWidget.builder(Text.translatable("screen.schal_space_program.laptop_logout"),
                    button -> { stage = Stage.LOGIN; notice = ""; init(); })
                    .dimensions(width / 2 - 48, height / 2 + 72, 96, 20).build());
        } else if (stage == Stage.SETTINGS) {
            addDrawableChild(ButtonWidget.builder(Text.translatable("screen.schal_space_program.settings_wifi"),
                    button -> { stage = Stage.NETWORK; notice = ""; init(); })
                    .dimensions(width / 2 - 82, height / 2 - 48, 164, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.translatable("screen.schal_space_program.settings_display"),
                    button -> notice = "screen.schal_space_program.settings_display_info")
                    .dimensions(width / 2 - 82, height / 2 - 22, 164, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.translatable("screen.schal_space_program.settings_language"),
                    button -> notice = "screen.schal_space_program.settings_language_info")
                    .dimensions(width / 2 - 82, height / 2 + 4, 164, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.translatable("screen.schal_space_program.settings_account"),
                    button -> notice = "screen.schal_space_program.settings_account_info")
                    .dimensions(width / 2 - 82, height / 2 + 30, 164, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.translatable("screen.schal_space_program.music_back"),
                    button -> { stage = Stage.DESKTOP; notice = ""; init(); })
                    .dimensions(width / 2 - 42, height / 2 + 73, 84, 20).build());
        } else if (stage == Stage.NETWORK) {
            addDrawableChild(ButtonWidget.builder(Text.translatable(wifiEnabled
                    ? "screen.schal_space_program.network_wifi_on"
                    : "screen.schal_space_program.network_wifi_off"),
                    button -> { wifiEnabled = !wifiEnabled; init(); })
                    .dimensions(width / 2 - 82, height / 2 - 42, 164, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.translatable(mobileDataEnabled
                    ? "screen.schal_space_program.network_mobile_on"
                    : "screen.schal_space_program.network_mobile_off"),
                    button -> { mobileDataEnabled = !mobileDataEnabled; init(); })
                    .dimensions(width / 2 - 82, height / 2 - 12, 164, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.translatable("screen.schal_space_program.music_back"),
                    button -> { stage = Stage.SETTINGS; notice = ""; init(); })
                    .dimensions(width / 2 - 42, height / 2 + 73, 84, 20).build());
        } else if (stage == Stage.MUSIC) {
            addDrawableChild(ButtonWidget.builder(Text.translatable("screen.schal_space_program.music_back"),
                    button -> { stage = Stage.DESKTOP; musicPlaying = false; init(); })
                    .dimensions(width / 2 - 130, height / 2 + 73, 62, 20).build());
            for (int i = 0; i < 3; i++) {
                final int track = i;
                addDrawableChild(ButtonWidget.builder(Text.translatable("screen.schal_space_program.music_track_" + (i + 1)),
                        button -> { selectedTrack = track; musicPlaying = false; })
                        .dimensions(width / 2 - 92, height / 2 - 47 + i * 27, 184, 22).build());
            }
            addDrawableChild(ButtonWidget.builder(Text.translatable(musicPlaying
                    ? "screen.schal_space_program.music_pause" : "screen.schal_space_program.music_play"),
                    button -> { musicPlaying = !musicPlaying; init(); })
                    .dimensions(width / 2 - 48, height / 2 + 31, 96, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.translatable("screen.schal_space_program.music_premium"),
                    button -> notice = "screen.schal_space_program.music_premium_coming")
                    .dimensions(width / 2 + 55, height / 2 + 73, 75, 20).build());
        }
    }

    private void addAccountFields(boolean registering) {
        int left = (width - backgroundWidth) / 2;
        int centerX = width / 2;
        int fieldWidth = 154;
        int fieldX = centerX - fieldWidth / 2;
        int firstY = height / 2 - (registering ? 13 : 2);

        usernameField = new TextFieldWidget(textRenderer, fieldX, firstY, fieldWidth, 18,
                Text.translatable("screen.schal_space_program.username"));
        usernameField.setMaxLength(24);
        usernameField.setPlaceholder(Text.translatable("screen.schal_space_program.username"));
        addDrawableChild(usernameField);

        passwordField = new TextFieldWidget(textRenderer, fieldX, firstY + 25, fieldWidth, 18,
                Text.translatable("screen.schal_space_program.password"));
        passwordField.setMaxLength(64);
        passwordField.setPlaceholder(Text.translatable("screen.schal_space_program.password"));
        passwordField.setRenderTextProvider((value, firstCharacterIndex) ->
                Text.literal("*".repeat(value.length())).asOrderedText());
        addDrawableChild(passwordField);

        if (registering) {
            repeatPasswordField = new TextFieldWidget(textRenderer, fieldX, firstY + 50, fieldWidth, 18,
                    Text.translatable("screen.schal_space_program.repeat_password"));
            repeatPasswordField.setMaxLength(64);
            repeatPasswordField.setPlaceholder(Text.translatable("screen.schal_space_program.repeat_password"));
            repeatPasswordField.setRenderTextProvider((value, firstCharacterIndex) ->
                    Text.literal("*".repeat(value.length())).asOrderedText());
            addDrawableChild(repeatPasswordField);
        }

        Text buttonText = registering
                ? Text.translatable("screen.schal_space_program.create_account")
                : Text.translatable("screen.schal_space_program.login");
        addDrawableChild(ButtonWidget.builder(buttonText, button -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText();
            if (username.isEmpty() || password.isEmpty()) {
                notice = "screen.schal_space_program.fill_fields";
                return;
            }
            if (registering) {
                if (password.length() < 6) {
                    notice = "screen.schal_space_program.password_too_short";
                    return;
                }
                if (!password.equals(repeatPasswordField.getText())) {
                    notice = "screen.schal_space_program.password_mismatch";
                    return;
                }
                createdUsername = username;
                createdPassword = password;
                stage = Stage.LOGIN;
                notice = "screen.schal_space_program.account_created";
                init();
            } else {
                if (username.equals(createdUsername) && password.equals(createdPassword)
                        && !createdUsername.isEmpty()) {
                    stage = Stage.DESKTOP;
                    notice = "";
                    init();
                } else {
                    notice = "screen.schal_space_program.login_failed";
                }
            }
        }).dimensions(centerX - 48, firstY + (registering ? 75 : 50), 96, 20).build());
    }

    @Override
    public void tick() {
        super.tick();
        if (stage == Stage.STARTUP && ++startupTicks >= STARTUP_TICKS) {
            stage = Stage.REGISTER;
            init();
        }
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int left = (width - backgroundWidth) / 2;
        int top = (height - backgroundHeight) / 2;

        if (stage == Stage.STARTUP) {
            drawStartupScreen(context, left, top);
            return;
        }

        context.fill(left, top, left + backgroundWidth, top + backgroundHeight, 0xFF91D8F2);
        if (stage == Stage.DESKTOP) {
            context.fill(left + 8, top + 8, left + backgroundWidth - 8, top + backgroundHeight - 8, 0xFF1679C5);
            context.drawText(textRenderer, Text.literal("SchalOS"), left + 14, top + 14, 0xFFFFFFFF, false);
            drawTile(context, left + 25, top + 53, Text.translatable("screen.schal_space_program.laptop_files"));
            drawTile(context, left + 91, top + 53, Text.translatable("screen.schal_space_program.laptop_settings"));
            drawTile(context, left + 157, top + 53, Text.translatable("screen.schal_space_program.laptop_browser"));
            drawTile(context, left + 223, top + 53, Text.translatable("screen.schal_space_program.laptop_shop"));
            Text musicLabel = Text.translatable("screen.schal_space_program.music_app_name");
            context.drawText(textRenderer, musicLabel, width / 2 - textRenderer.getWidth(musicLabel) / 2,
                    top + 152, 0xFFFFFFFF, false);
            return;
        }
        if (stage == Stage.NETWORK) {
            drawNetworkScreen(context, left, top);
            return;
        }
        if (stage == Stage.MUSIC) {
            drawMusicScreen(context, left, top);
            return;
        }
        if (stage == Stage.SETTINGS) {
            drawSettingsScreen(context, left, top);
            return;
        }

        context.fill(left + 10, top + 10, left + backgroundWidth - 10, top + backgroundHeight - 10, 0xFF91D8F2);
        Text logo = Text.literal("SchalOS");
        context.drawText(textRenderer, logo, width / 2 - textRenderer.getWidth(logo) / 2, top + 12,
                0xFFFFFFFF, false);

        // The player skin will replace this temporary avatar placeholder in a later 3D-screen pass.
        context.fill(width / 2 - 17, top + 34, width / 2 + 17, top + 68, 0xFF1679C5);
        context.fill(width / 2 - 9, top + 40, width / 2 + 9, top + 58, 0xFFFFFFFF);
        Text heading = Text.translatable(stage == Stage.REGISTER
                ? "screen.schal_space_program.create_account"
                : "screen.schal_space_program.welcome_back");
        context.drawText(textRenderer, heading, width / 2 - textRenderer.getWidth(heading) / 2,
                top + 72, 0xFFFFFFFF, false);
        if (!notice.isEmpty()) {
            Text message = Text.translatable(notice);
            context.drawText(textRenderer, message, width / 2 - textRenderer.getWidth(message) / 2,
                    top + 153, 0xFF145477, false);
        }
    }

    private void drawSettingsScreen(DrawContext context, int left, int top) {
        context.fill(left, top, left + backgroundWidth, top + backgroundHeight, 0xFF91D8F2);
        context.fill(left + 8, top + 8, left + backgroundWidth - 8, top + backgroundHeight - 8, 0xFF1679C5);
        Text title = Text.translatable("screen.schal_space_program.laptop_settings");
        context.drawText(textRenderer, title, width / 2 - textRenderer.getWidth(title) / 2,
                top + 12, 0xFFFFFFFF, true);
        Text subtitle = Text.translatable("screen.schal_space_program.settings_choose_category");
        context.drawText(textRenderer, subtitle, width / 2 - textRenderer.getWidth(subtitle) / 2,
                top + 34, 0xFFFFFFFF, false);
        if (!notice.isEmpty()) {
            Text message = Text.translatable(notice);
            context.drawText(textRenderer, message, width / 2 - textRenderer.getWidth(message) / 2,
                    top + 151, 0xFFFFFFFF, false);
        }
    }


    private void drawNetworkScreen(DrawContext context, int left, int top) {
        context.fill(left, top, left + backgroundWidth, top + backgroundHeight, 0xFF91D8F2);
        context.fill(left + 8, top + 8, left + backgroundWidth - 8, top + backgroundHeight - 8, 0xFF1679C5);
        Text title = Text.translatable("screen.schal_space_program.network_title");
        context.drawText(textRenderer, title, width / 2 - textRenderer.getWidth(title) / 2,
                top + 12, 0xFFFFFFFF, true);
        Text wifi = Text.translatable("screen.schal_space_program.network_router_status");
        context.drawText(textRenderer, wifi, left + 18, top + 37, 0xFFFFFFFF, false);
        Text sim = Text.translatable("screen.schal_space_program.network_sim_status");
        context.drawText(textRenderer, sim, left + 18, top + 65, 0xFFFFFFFF, false);
        Text connection = Text.translatable(wifiEnabled || mobileDataEnabled
                ? "screen.schal_space_program.network_searching"
                : "screen.schal_space_program.network_offline");
        context.drawText(textRenderer, connection, left + 18, top + 104, 0xFFFFFFFF, false);
        Text note = Text.translatable("screen.schal_space_program.network_prototype");
        context.drawText(textRenderer, note, left + 18, top + 132, 0xFFD8F3FF, false);
    }

    private void drawMusicScreen(DrawContext context, int left, int top) {
        context.fill(left, top, left + backgroundWidth, top + backgroundHeight, 0xFF91D8F2);
        context.fill(left + 8, top + 8, left + backgroundWidth - 8, top + backgroundHeight - 8, 0xFF1679C5);
        Text title = Text.literal("Schal Music");
        context.drawText(textRenderer, title, width / 2 - textRenderer.getWidth(title) / 2, top + 12, 0xFFFFFFFF, true);
        Text library = Text.translatable("screen.schal_space_program.music_library");
        context.drawText(textRenderer, library, left + 18, top + 34, 0xFFFFFFFF, false);
        if (client != null && client.world != null && SchalGameRules.areMusicAdsEnabled(client.world)) {
            Text ad = Text.translatable("screen.schal_space_program.music_ad_supported");
            context.fill(left + 12, top + 146, left + backgroundWidth - 12, top + 164, 0xFF0D527E);
            context.drawText(textRenderer, ad, width / 2 - textRenderer.getWidth(ad) / 2,
                    top + 151, 0xFFFFFFFF, false);
        }
        if (!notice.isEmpty()) {
            Text message = Text.translatable(notice);
            context.drawText(textRenderer, message, width / 2 - textRenderer.getWidth(message) / 2,
                    top + 169, 0xFFFFFFFF, false);
        }
    }

    private void drawStartupScreen(DrawContext context, int left, int top) {
        context.fill(left, top, left + backgroundWidth, top + backgroundHeight, 0xFF91D8F2);
        int centerX = left + backgroundWidth / 2;
        int logoY = top + 70;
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
        context.drawText(textRenderer, label, x + (48 - labelWidth) / 2, y + 37, 0xFFFFFFFF, false);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        if (stage == Stage.STARTUP) return;
        if (stage == Stage.REGISTER || stage == Stage.LOGIN) {
            Text hint = Text.translatable("screen.schal_space_program.account_hint");
            context.drawText(textRenderer, hint, width / 2 - textRenderer.getWidth(hint) / 2,
                    (height - backgroundHeight) / 2 + 174, 0xFF145477, false);
        }
    }
}

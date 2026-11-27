package pl.nameproject.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import pl.nameproject.NameConfig;

public class MainScreen extends Screen {
    private static final int W = 240, H = 170;

    public MainScreen() {
        super(Text.literal("Name Project"));
    }

    @Override
    protected void init() {
        int left = (width - W) / 2;
        int top = (height - H) / 2;
        NameConfig cfg = NameConfig.INSTANCE;

        addDrawableChild(new FancyButton(left + 20, top + 62, W - 40, 26,
                () -> Text.literal("Nick: " + (cfg.enabled ? "§aWŁĄCZONY" : "§cWYŁĄCZONY")),
                () -> cfg.enabled ? 0xFF55FF55 : 0xFFFF5555,
                b -> {
                    if (!cfg.enabled && !NameConfig.isValid(cfg.name)) {
                        client.setScreen(new NameScreen(this));
                        return;
                    }
                    cfg.enabled = !cfg.enabled;
                    NameConfig.save();
                }));

        addDrawableChild(new FancyButton(left + 20, top + 94, W - 40, 26,
                () -> Text.literal("Name project"),
                () -> 0xFF55CCFF,
                b -> client.setScreen(new NameScreen(this))));

        addDrawableChild(new FancyButton(left + 20, top + 126, W - 40, 26,
                () -> Text.literal("Zamknij"),
                () -> 0xFF888899,
                b -> close()));
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.renderBackground(ctx, mouseX, mouseY, delta);
        int left = (width - W) / 2;
        int top = (height - H) / 2;
        ctx.fill(left - 2, top - 2, left + W + 2, top + H + 2, 0x66000000);
        ctx.fillGradient(left, top, left + W, top + H, 0xFF1B1E2B, 0xFF12141D);
        ctx.fill(left, top, left + W, top + 3, 0xFF55CCFF);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        int top = (height - H) / 2;
        NameConfig cfg = NameConfig.INSTANCE;
        String current = NameConfig.isValid(cfg.name) ? cfg.name : "— brak —";

        ctx.drawCenteredTextWithShadow(textRenderer, "§l§bNAME PROJECT", width / 2, top + 14, 0xFFFFFFFF);
        ctx.drawCenteredTextWithShadow(textRenderer, "Aktualny nick: §f" + current, width / 2, top + 36, 0xFFAAAAAA);
        ctx.drawCenteredTextWithShadow(textRenderer, "Widoczny tylko dla Ciebie", width / 2, top + 47, 0xFF666677);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}

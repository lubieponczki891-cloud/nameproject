package pl.nameproject.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import pl.nameproject.NameConfig;

public class NameScreen extends Screen {
    private static final int W = 260, H = 190;
    private final Screen parent;
    private TextFieldWidget field;
    private String error = "";

    public NameScreen(Screen parent) {
        super(Text.literal("Name project"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int left = (width - W) / 2;
        int top = (height - H) / 2;

        field = new TextFieldWidget(textRenderer, left + 20, top + 55, W - 40, 20, Text.literal("Nazwa"));
        field.setMaxLength(15);
        field.setTextPredicate(s -> s.matches("[A-Za-z0-9]*"));
        field.setText(NameConfig.INSTANCE.name);
        field.setPlaceholder(Text.literal("§7wpisz nazwę (3-15)"));
        addDrawableChild(field);
        setInitialFocus(field);

        addDrawableChild(new FancyButton(left + 20, top + 95, W - 40, 24,
                () -> Text.literal("Zatwierdź"), () -> 0xFF55FF55, b -> confirm()));

        addDrawableChild(new FancyButton(left + 20, top + 123, W - 40, 24,
                () -> Text.literal("Wpisz na czacie"), () -> 0xFFFFCC33,
                b -> {
                    NameConfig.INSTANCE.awaitingChat = true;
                    client.setScreen(null);
                    client.player.sendMessage(Text.literal(
                            "§b[Name Project] §fWpisz nazwę na czacie (3-15 liter/cyfr) i wyślij."), false);
                }));

        addDrawableChild(new FancyButton(left + 20, top + 151, W - 40, 24,
                () -> Text.literal("Wróć"), () -> 0xFF888899,
                b -> client.setScreen(parent)));
    }

    private void confirm() {
        String s = field.getText().trim();
        if (!NameConfig.isValid(s)) {
            error = "Nazwa musi mieć 3-15 znaków (litery/cyfry)!";
            return;
        }
        NameConfig.INSTANCE.name = s;
        NameConfig.INSTANCE.enabled = true;
        NameConfig.save();
        client.setScreen(parent);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.key() == 257 || input.key() == 335) { // ENTER
            confirm();
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.renderBackground(ctx, mouseX, mouseY, delta);
        int left = (width - W) / 2;
        int top = (height - H) / 2;
        ctx.fill(left - 2, top - 2, left + W + 2, top + H + 2, 0x66000000);
        ctx.fillGradient(left, top, left + W, top + H, 0xFF1B1E2B, 0xFF12141D);
        ctx.fill(left, top, left + W, top + 3, 0xFFFFCC33);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        int top = (height - H) / 2;
        ctx.drawCenteredTextWithShadow(textRenderer, "§l§eNAZWA PROJEKTU", width / 2, top + 14, 0xFFFFFFFF);
        ctx.drawCenteredTextWithShadow(textRenderer, "Litery i cyfry, 3-15 znaków", width / 2, top + 32, 0xFF888899);
        if (!error.isEmpty()) {
            ctx.drawCenteredTextWithShadow(textRenderer, error, width / 2, top + 80, 0xFFFF5555);
        }
    }

    @Override
    public void close() {
        client.setScreen(parent);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}

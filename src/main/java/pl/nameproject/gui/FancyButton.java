package pl.nameproject.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.function.Supplier;

/** Płaski przycisk z podświetleniem i kolorowym paskiem akcentu. */
public class FancyButton extends ButtonWidget {
    private final Supplier<Integer> accent;
    private final Supplier<Text> label;

    public FancyButton(int x, int y, int w, int h, Supplier<Text> label, Supplier<Integer> accent, PressAction action) {
        super(x, y, w, h, label.get(), action, DEFAULT_NARRATION_SUPPLIER);
        this.accent = accent;
        this.label = label;
    }

    @Override
    public void renderWidget(DrawContext ctx, int mouseX, int mouseY, float delta) {
        setMessage(label.get());
        boolean hover = isHovered() && active;
        int bg = !active ? 0xFF2A2A33 : hover ? 0xFF3A3F55 : 0xFF262A3A;
        int acc = accent.get();

        ctx.fill(getX(), getY(), getX() + width, getY() + height, bg);
        ctx.fill(getX(), getY(), getX() + 3, getY() + height, acc);
        if (hover) ctx.fill(getX(), getY() + height - 1, getX() + width, getY() + height, acc);

        var tr = MinecraftClient.getInstance().textRenderer;
        int color = active ? 0xFFFFFFFF : 0xFF777777;
        ctx.drawCenteredTextWithShadow(tr, getMessage(), getX() + width / 2 + 1,
                getY() + (height - 8) / 2, color);
    }
}

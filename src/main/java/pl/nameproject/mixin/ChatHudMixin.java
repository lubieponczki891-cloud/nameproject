package pl.nameproject.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import pl.nameproject.NameConfig;

import java.util.Optional;

@Mixin(ChatHud.class)
public abstract class ChatHudMixin {
    @ModifyVariable(
            method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V",
            at = @At("HEAD"), argsOnly = true)
    private Text nameproject$replaceName(Text message) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || !NameConfig.INSTANCE.isActive()) return message;

        String real = mc.getSession().getUsername();
        String fake = NameConfig.INSTANCE.name;
        if (!message.getString().contains(real)) return message;

        MutableText out = Text.empty();
        message.visit((style, str) -> {
            out.append(Text.literal(str.replace(real, fake)).setStyle(style));
            return Optional.empty();
        }, Style.EMPTY);
        return out;
    }
}

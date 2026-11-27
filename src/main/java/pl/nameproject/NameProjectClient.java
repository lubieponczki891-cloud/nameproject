package pl.nameproject;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import pl.nameproject.gui.MainScreen;

public class NameProjectClient implements ClientModInitializer {
    public static KeyBinding openKey;

    @Override
    public void onInitializeClient() {
        NameConfig.load();

        openKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nameproject.open",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_P,
                KeyBinding.Category.create(Identifier.of("nameproject", "main"))
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new MainScreen());
                }
            }
        });

        // Nazwa wpisana na czacie jest przechwytywana i NIE leci na serwer
        ClientSendMessageEvents.ALLOW_CHAT.register(message -> {
            NameConfig cfg = NameConfig.INSTANCE;
            if (!cfg.awaitingChat) return true;

            cfg.awaitingChat = false;
            MinecraftClient mc = MinecraftClient.getInstance();
            String input = message.trim();

            if (NameConfig.isValid(input)) {
                cfg.name = input;
                cfg.enabled = true;
                NameConfig.save();
                mc.player.sendMessage(Text.literal("§b[Name Project] §aUstawiono nick: " + input), false);
            } else {
                mc.player.sendMessage(Text.literal("§b[Name Project] §cNieprawidłowa nazwa! 3-15 znaków (litery/cyfry)."), false);
            }
            return false;
        });
    }
}

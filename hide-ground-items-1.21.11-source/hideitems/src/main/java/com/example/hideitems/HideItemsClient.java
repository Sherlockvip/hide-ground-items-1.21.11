package com.example.hideitems;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Formatting;
import org.lwjgl.glfw.GLFW;

public class HideItemsClient implements ClientModInitializer {
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        HideItemsConfig.load();

        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.hideitems.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_H,
                KeyBinding.Category.create(Identifier.of("hideitems", "main"))));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                HideItemsConfig.hideItems = !HideItemsConfig.hideItems;
                HideItemsConfig.save();
                if (client.player != null) {
                    client.player.sendMessage(Text.literal("Ground items: ")
                            .append(HideItemsConfig.hideItems
                                    ? Text.literal("HIDDEN").formatted(Formatting.RED)
                                    : Text.literal("SHOWN").formatted(Formatting.GREEN)), true);
                }
            }
        });
    }
}

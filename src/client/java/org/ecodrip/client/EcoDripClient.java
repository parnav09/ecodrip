package org.ecodrip.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.inventory.EnchantmentScreen;
import net.minecraft.resources.Identifier;
import org.ecodrip.EcoDrip;
import org.ecodrip.client.gui.EcoDripSidePanel;
import org.ecodrip.client.tracking.DropTracker;
import org.ecodrip.client.tracking.EcoDripHud;
import org.lwjgl.glfw.GLFW;

public final class EcoDripClient implements ClientModInitializer {
    private static final EcoDripSidePanel PANEL = new EcoDripSidePanel();
    private static KeyMapping toggleKey;

    @Override
    public void onInitializeClient() {
        EcoDripHud.initialize();

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(EcoDrip.MOD_ID, "main")
        );
        toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.ecodrip.toggle",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_K,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) {
                togglePanelAndHud();
            }
        });

        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (!(screen instanceof EnchantmentScreen)) return;

            ScreenKeyboardEvents.afterKeyPress(screen).register((scr, keyEvent) -> {
                if (toggleKey.matches(keyEvent)) {
                    togglePanelAndHud();
                }
            });
        });

        EcoDrip.LOGGER.info("EcoDrip client initialized with K keybind.");
    }

    private static void togglePanelAndHud() {
        PANEL.toggle();
        DropTracker tracker = EcoDripClientState.drops();
        if (PANEL.isOpen() && !tracker.active()) {
            tracker.start(tracker.goal());
        } else if (!PANEL.isOpen() && tracker.active()) {
            tracker.stop();
        }
    }

    public static EcoDripSidePanel panel() {
        return PANEL;
    }
}

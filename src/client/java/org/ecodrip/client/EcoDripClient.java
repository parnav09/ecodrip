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
                InputConstants.KEY_K,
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
                if (keyEvent.key() == InputConstants.KEY_K) {
                    togglePanelAndHud();
                }
            });

            ScreenEvents.afterRender(screen).register((scr, graphics, mouseX, mouseY, delta) -> {
                DropTracker drops = EcoDripClientState.drops();
                String badge = "EcoDrip [K]: " + (PANEL.isOpen() ? "ON" : "OFF");
                graphics.fill(8, 8, 8 + client.font.width(badge) + 8, 22, 0xCC12151C);
                graphics.text(client.font, badge, 12, 11, 0xFF67E8F9, false);

                if (PANEL.isOpen()) {
                    String line1 = "Drops: " + drops.count() + " / " + drops.goal();
                    String line2 = drops.active() ? "Status: ARMED" : "Status: IDLE";
                    graphics.fill(8, 26, 136, 56, 0xE612151C);
                    graphics.text(client.font, line1, 12, 30, 0xFFFFFFFF, false);
                    graphics.text(client.font, line2, 12, 42, 0xFFCBD5E1, false);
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

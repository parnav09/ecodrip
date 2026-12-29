package org.ecodrip.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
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
    private static KeyMapping hudToggleKey;

    @Override
    public void onInitializeClient() {
        EcoDripHud.initialize();

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(EcoDrip.MOD_ID, "main")
        );
        hudToggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.ecodrip.toggle_hud",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (hudToggleKey.consumeClick()) {
                DropTracker tracker = EcoDripClientState.drops();
                if (tracker.active()) tracker.stop();
                else tracker.start(tracker.goal());
            }
        });

        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (!(screen instanceof EnchantmentScreen)) return;

            int iconX = 8;
            int iconY = 8;
            int iconW = 56;
            int iconH = 18;

            ScreenEvents.afterRender(screen).register((scr, graphics, mouseX, mouseY, delta) -> {
                graphics.fill(iconX, iconY, iconX + iconW, iconY + iconH, 0xE6181C24);
                graphics.text(client.font, "EcoDrip", iconX + 8, iconY + 5, 0xFF67E8F9, false);

                PANEL.setPosition(iconX, iconY + iconH + 4);
                PANEL.render(graphics, client.font);
            });

            ScreenEvents.afterMouseClick(screen).register((scr, click, consumed) -> {
                if (consumed) return;
                if (click.button() == 0 && click.x() >= iconX && click.x() <= iconX + iconW
                        && click.y() >= iconY && click.y() <= iconY + iconH) {
                    PANEL.toggle();
                    return;
                }
                PANEL.mouseClicked(click.x(), click.y(), click.button());
            });
        });

        EcoDrip.LOGGER.info("EcoDrip client initialized.");
    }
}

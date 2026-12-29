package org.ecodrip.client;

import net.fabricmc.api.ClientModInitializer;
import org.ecodrip.EcoDrip;
import org.ecodrip.client.gui.EcoDripSidePanel;
import org.ecodrip.client.tracking.EcoDripHud;

public final class EcoDripClient implements ClientModInitializer {
    private static final EcoDripSidePanel PANEL = new EcoDripSidePanel();

    @Override
    public void onInitializeClient() {
        EcoDripHud.initialize();
        EcoDrip.LOGGER.info("EcoDrip client initialized.");
    }

    public static EcoDripSidePanel panel() {
        return PANEL;
    }
}

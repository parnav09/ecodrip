package org.ecodrip.client;

import net.fabricmc.api.ClientModInitializer;
import org.ecodrip.EcoDrip;
import org.ecodrip.client.gui.EcoDripSidePanel;

public final class EcoDripClient implements ClientModInitializer {
    private static final EcoDripSidePanel PANEL = new EcoDripSidePanel();

    @Override
    public void onInitializeClient() {
        EcoDrip.LOGGER.info("EcoDrip client initialized.");
    }

    public static EcoDripSidePanel panel() {
        return PANEL;
    }
}

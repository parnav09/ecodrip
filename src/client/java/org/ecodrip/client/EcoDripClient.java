package org.ecodrip.client;
import net.fabricmc.api.ClientModInitializer;
import org.ecodrip.EcoDrip;
public final class EcoDripClient implements ClientModInitializer {
  @Override public void onInitializeClient() { EcoDrip.LOGGER.info("EcoDrip client initialized."); }
}

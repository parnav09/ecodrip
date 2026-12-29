package org.ecodrip;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public final class EcoDrip implements ModInitializer {
  public static final String MOD_ID = "ecodrip";
  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
  @Override public void onInitialize() { LOGGER.info("EcoDrip initialized."); }
  public static Identifier id(String path) { return Identifier.fromNamespaceAndPath(MOD_ID, path); }
}

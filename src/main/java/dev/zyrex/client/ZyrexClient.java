package dev.zyrex.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ZyrexClient implements ClientModInitializer {
    public static final String MOD_ID = "zyrex";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Zyrex Client starter loaded for Minecraft 1.21.11.");
        LOGGER.info("This starter build currently contains the client bootstrap only.");
    }
}

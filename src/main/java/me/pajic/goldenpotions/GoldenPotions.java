package me.pajic.goldenpotions;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import me.pajic.goldenpotions.config.ModConfig;
import me.pajic.goldenpotions.mixson.AssetPatches;
import me.pajic.goldenpotions.mixson.MixsonHelper;
import me.pajic.goldenpotions.platform.MultiLoaderUtil;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GoldenPotions {

    public static final String MOD_ID = /*$ mod_id*/ "goldenpotions";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static ModConfig CONFIG = ConfigApiJava.registerAndLoadConfig(ModConfig::new);

    public static void onInitialize() {
        MixsonHelper.setDebugFlags();
    }

    public static void onInitializeClient() {
        AssetPatches.init();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static void debugLog(String message, Object ... args) {
        if (MultiLoaderUtil.INSTANCE.isDevEnv()) LOGGER.info(message, args);
    }
}

package dev.bottmc.totemplus;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BottTotemClient implements ClientModInitializer {
    public static final String MOD_ID = "bott_totem_plus";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static int totalPops;
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath(MOD_ID, "controls"));
    private static final KeyMapping TOGGLE_HUD = new KeyMapping(
            "key.bott_totem_plus.toggle_hud", InputConstants.Type.KEYSYM,
            72, CATEGORY);

    @Override
    public void onInitializeClient() {
        TotemConfig.load();
        KeyMappingHelper.registerKeyMapping(TOGGLE_HUD);
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (TOGGLE_HUD.consumeClick()) {
                TotemConfig.hudEnabled = !TotemConfig.hudEnabled;
                TotemConfig.save();
            }
            TotemTracker.tick(client);
        });
        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath(MOD_ID, "totem_hud"), TotemHud::render);
        LOGGER.info("BOTT TOTEM+ initialized. Press H to toggle the HUD.");
    }

    public static int getTotalPops() { return totalPops; }
    public static void incrementPops() { totalPops++; }
    public static void resetPops() { totalPops = 0; }
}

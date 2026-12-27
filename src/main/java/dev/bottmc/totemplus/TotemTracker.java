package dev.bottmc.totemplus;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Items;

public final class TotemTracker {
    private static int previousCount = -1;
    private static int flashTicks;
    private TotemTracker() { }

    public static void tick(Minecraft client) {
        if (client.player == null) { previousCount = -1; flashTicks = 0; return; }
        int count = countTotems(client);
        // Client-only fallback: a decrease in carried totems is treated as a pop.
        // Moving/dropping a totem can also trigger this; a future server-aware detector can improve it.
        if (previousCount >= 0 && count < previousCount) {
            BottTotemClient.incrementPops();
            flashTicks = TotemConfig.flashEnabled ? 9 : 0;
        }
        previousCount = count;
        if (flashTicks > 0) flashTicks--;
    }

    public static int countTotems(Minecraft client) {
        if (client.player == null) return 0;
        int count = 0;
        var inventory = client.player.getInventory();
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            var stack = inventory.getItem(slot);
            if (stack.is(Items.TOTEM_OF_UNDYING)) count += stack.getCount();
        }
        return count;
    }

    public static int getFlashTicks() { return flashTicks; }
}

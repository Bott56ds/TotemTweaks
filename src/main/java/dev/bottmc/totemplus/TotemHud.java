package dev.bottmc.totemplus;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.Items;

public final class TotemHud {
    private TotemHud() { }

    public static void render(GuiGraphicsExtractor graphics, net.minecraft.client.DeltaTracker deltaTracker) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || !TotemConfig.hudEnabled) return;

        int x = TotemConfig.hudX;
        int y = TotemConfig.hudY;
        int inventoryCount = TotemTracker.countTotems(client);
        boolean mainHand = client.player.getMainHandItem().is(Items.TOTEM_OF_UNDYING);
        boolean offHand = client.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING);
        int color = TotemConfig.hudColor;
        String title = "BOTT TOTEM+";
        String hands = "Main: " + (mainHand ? "TOTEM" : "- ") + "  Off: " + (offHand ? "TOTEM" : "-");
        String inventory = "Totems: " + inventoryCount;
        String pops = "Pops: " + BottTotemClient.getTotalPops();
        int width = Math.max(client.font.width(title), client.font.width(hands));
        if (TotemConfig.showInventoryCount) width = Math.max(width, client.font.width(inventory));
        if (TotemConfig.showPopCounter) width = Math.max(width, client.font.width(pops));
        int lines = 2 + (TotemConfig.showInventoryCount ? 1 : 0) + (TotemConfig.showPopCounter ? 1 : 0);
        int height = lines * 11 + 8;

        graphics.fill(x - 5, y - 5, x + width + 5, y + height, 0xC9101420);
        graphics.fill(x - 5, y - 5, x + width + 5, y - 2, color);
        graphics.text(client.font, title, x, y, color, true);
        graphics.text(client.font, hands, x, y + 12, 0xFFFFFFFF, true);
        int lineY = y + 24;
        if (TotemConfig.showInventoryCount) {
            graphics.text(client.font, inventory, x, lineY, 0xFFB8C4D8, true);
            lineY += 11;
        }
        if (TotemConfig.showPopCounter) graphics.text(client.font, pops, x, lineY, 0xFFB8C4D8, true);

        if (TotemTracker.getFlashTicks() > 0) {
            int alpha = Math.min(70, TotemTracker.getFlashTicks() * 8);
            graphics.fill(0, 0, graphics.guiWidth(), graphics.guiHeight(), (alpha << 24) | (color & 0x00FFFFFF));
        }
    }
}

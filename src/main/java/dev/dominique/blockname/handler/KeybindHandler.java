package dev.dominique.blockname.handler;

import dev.dominique.blockname.BlockNameClient;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class KeybindHandler {

    public static void onTick(Minecraft client) {
        if (client.player == null) return;

        // Touche Scan (F9)
        while (BlockNameClient.toggleScanKey.consumeClick()) {
            ClientTickHandler.toggleScan();
            boolean active = ClientTickHandler.isScanActive();
            client.gui.hud.setOverlayMessage(
                    Component.translatable(
                            active ? "blockname.hud.scan_on" : "blockname.hud.scan_off"
                    ),
                    true
            );
        }

        // Touche Debug (F10)
        while (BlockNameClient.toggleDebugKey.consumeClick()) {
            ClientTickHandler.toggleDebug();
            boolean active = ClientTickHandler.isDebugActive();
            client.gui.hud.setOverlayMessage(
                    Component.translatable(
                            active ? "blockname.hud.debug_on" : "blockname.hud.debug_off"
                    ),
                    true
            );
        }
    }
}

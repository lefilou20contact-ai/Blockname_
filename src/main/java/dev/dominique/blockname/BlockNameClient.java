package dev.dominique.blockname;

import dev.dominique.blockname.config.BlockNameConfig;
import dev.dominique.blockname.handler.ClientTickHandler;
import dev.dominique.blockname.handler.KeybindHandler;
import dev.dominique.blockname.ui.BlockNameHud;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.platform.InputConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public class BlockNameClient implements ClientModInitializer {

    public static final String MOD_ID  = "blockname";
    public static final Logger LOGGER  = LoggerFactory.getLogger(MOD_ID);

    public static KeyMapping toggleScanKey;
    public static KeyMapping toggleDebugKey;

    @Override
    public void onInitializeClient() {
        LOGGER.info("[BlockName] Initialisation...");

        // 1. Config
        BlockNameConfig.load();

        // 2. Keybinds
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "main")
        );
        toggleScanKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.blockname.toggle_scan",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_F9,
                category
        ));

        toggleDebugKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.blockname.toggle_debug",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_F10,
                category
        ));

        // 3. HUD
        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath(MOD_ID, "hud"),
                graphics -> BlockNameHud.render(graphics, Minecraft.getInstance())
        );

        // 4. Tick
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            KeybindHandler.onTick(client);
            ClientTickHandler.onTick(client);
            BlockNameHud.tick();
        });

        LOGGER.info("[BlockName] Prêt ✔  (version {})", BlockNameConfig.MOD_VERSION);
    }
}

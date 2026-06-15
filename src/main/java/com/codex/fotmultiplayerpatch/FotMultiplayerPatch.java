package com.codex.fotmultiplayerpatch;

import com.mojang.authlib.minecraft.BanDetails;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(FotMultiplayerPatch.MOD_ID)
public final class FotMultiplayerPatch {
    public static final String MOD_ID = "fot_multiplayer_patch";
    private static final String FOT_MENU_CLASS = "com.example.flywheel_of_terror.fake_main_menu";

    public FotMultiplayerPatch() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onScreenInit(ScreenEvent.Init.Post event) {
        Screen screen = event.getScreen();
        if (!FOT_MENU_CLASS.equals(screen.getClass().getName())) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        Button button = Button.builder(
                Component.translatable("menu.multiplayer"),
                ignored -> minecraft.setScreen(new JoinMultiplayerScreen(screen))
        ).bounds(screen.width / 2 + 2, screen.height / 4 + 96, 98, 20).build();

        Component disabledReason = getMultiplayerDisabledReason(minecraft);
        button.active = disabledReason == null;
        if (disabledReason != null) {
            button.setTooltip(Tooltip.create(disabledReason));
        }

        event.addListener(button);
    }

    private static Component getMultiplayerDisabledReason(Minecraft minecraft) {
        if (minecraft.allowsMultiplayer()) {
            return null;
        }

        BanDetails banDetails = minecraft.multiplayerBan();
        if (banDetails != null) {
            return Component.translatable(banDetails.expires() == null
                    ? "title.multiplayer.disabled.banned.permanent"
                    : "title.multiplayer.disabled.banned.temporary");
        }

        return Component.translatable("title.multiplayer.disabled");
    }
}

package com.mrlion303.hidehud;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class HideHudForgeClient {
    @SubscribeEvent
    public void onHudPre(RenderGuiEvent.Pre event) {
        // Keep the general HUD render pass alive so title text and custom HUD
        // renderers can still run while the regular overlays are hidden.
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    }

    @SubscribeEvent
    public void onOverlayPre(RenderGuiOverlayEvent.Pre event) {
        if (isPersistentTextOverlay(event)) {
            // Titles, actionbar messages and subtitles must remain visible.
            RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
            return;
        }

        if (HideHudState.fullyHidden()) {
            event.setCanceled(true);
            return;
        }

        RenderSystem.setShaderColor(1f, 1f, 1f, HideHudState.visibilityAlpha());
    }

    @SubscribeEvent
    public void onOverlayPost(RenderGuiOverlayEvent.Post event) {
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    }

    @SubscribeEvent
    public void onHudPost(RenderGuiEvent.Post event) {
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    }

    @SubscribeEvent
    public void onHand(RenderHandEvent event) {
        if (HideHudState.hideHand) event.setCanceled(true);
    }

    private boolean isPersistentTextOverlay(RenderGuiOverlayEvent event) {
        var overlayId = event.getOverlay().id();
        return VanillaGuiOverlay.TITLE_TEXT.id().equals(overlayId)
            || VanillaGuiOverlay.RECORD_OVERLAY.id().equals(overlayId)
            || VanillaGuiOverlay.SUBTITLES.id().equals(overlayId);
    }
}

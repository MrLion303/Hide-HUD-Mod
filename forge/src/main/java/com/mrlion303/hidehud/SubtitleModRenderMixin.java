package com.mrlion303.hidehud;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Optional compatibility with Subtitle Mod.
 *
 * The target class is only resolved when Subtitle Mod is installed, so it is
 * not a required dependency of Hide HUD.
 */
@Pseudo
@Mixin(targets = "me.katto.subtitlemod.Client.SubtitleRender", remap = false)
public class SubtitleModRenderMixin {
    @Inject(method = "renderSubtitle", at = @At("HEAD"), require = 0)
    private static void keepSubtitlesVisible(GuiGraphics guiGraphics, CallbackInfo ci) {
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    }
}

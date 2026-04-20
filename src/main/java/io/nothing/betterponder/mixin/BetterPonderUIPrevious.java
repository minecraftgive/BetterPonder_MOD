package io.nothing.betterponder.mixin;

import net.createmod.catnip.gui.ScreenOpener;
import net.createmod.ponder.foundation.ui.PonderUI;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PonderUI.class)
public class BetterPonderUIPrevious {

    private static int lastBackTick = 0;
    private static final int backCooldown = 5;

    @Inject(method = "tick()V", at = @At("HEAD"))
    private void checkBackKey(CallbackInfo ci) {
        net.minecraft.client.Minecraft mc = net.minecraft.client.Minecraft.getInstance();
        if (mc == null) return;

        lastBackTick++;
        if (lastBackTick < backCooldown) return;

        long window = mc.getWindow().getWindow();

        // B = 66
        if (org.lwjgl.glfw.GLFW.glfwGetKey(window, 66) == org.lwjgl.glfw.GLFW.GLFW_PRESS) {
            ScreenOpener.openPreviousScreen((PonderUI) (Object) this, null);
            lastBackTick = 0;
        }
    }
}
package io.nothing.betterponder.mixin;

import net.createmod.ponder.foundation.ui.PonderUI;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PonderUI.class)
public class BetterPonderUISpeeder {

    private static final Logger LOGGER = org.slf4j.LoggerFactory.getLogger("BetterPonderUI");
    private static int currentSpeedLevel = 1;
    private static int lastKeyTick = 0;
    private static final int keyCooldown = 3;

    private static int getCurrentSpeedLevel() {
        return currentSpeedLevel;
    }

    private static void setSpeedLevel(int level) {
        currentSpeedLevel = Math.max(1, Math.min(10, level));
    }

    private static void adjustSpeed(int delta) {
        setSpeedLevel(currentSpeedLevel + delta);
    }

    private static void resetSpeed() {
        setSpeedLevel(1);
    }

    @Inject(method = "tick()V", at = @At(
            value = "INVOKE",
            target = "Lnet/createmod/ponder/foundation/PonderScene;tick()V"
    ))
    private void injectMultiTick(CallbackInfo ci) {
        if (currentSpeedLevel > 1) {
            PonderUI ui = (PonderUI) (Object) this;
            for (int i = 1; i < currentSpeedLevel; i++) {
                ui.getActiveScene().tick();
            }
        }
    }

    @Inject(method = "tick()V", at = @At("HEAD"))
    private void checkKeyInput(CallbackInfo ci) {
        net.minecraft.client.Minecraft mc = net.minecraft.client.Minecraft.getInstance();
        if (mc == null) return;

        lastKeyTick++;
        if (lastKeyTick < keyCooldown) return;

        long window = mc.getWindow().getWindow();

        // GLFW key codes: Z=90, X=88, C=67
        int zState = org.lwjgl.glfw.GLFW.glfwGetKey(window, 90);
        int xState = org.lwjgl.glfw.GLFW.glfwGetKey(window, 88);
        int cState = org.lwjgl.glfw.GLFW.glfwGetKey(window, 67);

        if (zState == org.lwjgl.glfw.GLFW.GLFW_PRESS) {
            resetSpeed();
            lastKeyTick = 0;
        } else if (xState == org.lwjgl.glfw.GLFW.GLFW_PRESS) {
            adjustSpeed(-1);
            lastKeyTick = 0;
        } else if (cState == org.lwjgl.glfw.GLFW.GLFW_PRESS) {
            adjustSpeed(1);
            lastKeyTick = 0;
        }
    }

    @Inject(method = "renderWidgets", at = @At("TAIL"))
    private void renderSpeedWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks, CallbackInfo ci) {
        graphics.pose().pushPose();
        graphics.pose().translate(0, 0, 500);
        int y = ((((net.createmod.ponder.foundation.ui.PonderUI) (Object) this).height - 21) - 60);
        int x = (((net.createmod.ponder.foundation.ui.PonderUI) (Object) this).width - 60) / 2;
        int color = currentSpeedLevel == 1 ? 0x888888 : 0x00FF00;
        graphics.drawCenteredString(Minecraft.getInstance().font, currentSpeedLevel + "x", x + 30, y + 5, color);
        graphics.pose().popPose();
    }
}
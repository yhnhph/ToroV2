package dev.torori.gui.api;

import dev.torori.gui.ClickGuiScreen;
import net.lax1dude.eaglercraft.internal.PlatformOpenGL;
import net.lax1dude.eaglercraft.opengl.GlStateManager;
import net.lax1dude.eaglercraft.opengl.RealOpenGLEnums;
import net.minecraft.client.Minecraft;

import java.util.ArrayList;

public class Component {

    public static final int Height = 14;

    public void renderComponent() {}

    public void updateComponent(int mouseX, int mouseY) {}

    public void mouseClicked(int mouseX, int mouseY, int button) {}

    public void mouseDragged(int mouseX, int mouseY, int button) {}

    public void mouseReleased(int mouseX, int mouseY, int mouseButton) {}

    public void keyTyped(char typedChar, int key) {}

    public void setOff(int newOff) {}

    public int getHeight() {
        return 0;
    }

    public static boolean isHover(int mx, int my, int x, int y, int w) {
        return mx >= x && mx <= x + w && my >= y && my <= y + Component.Height;
    }

    private static final ArrayList<int[]> clips = new ArrayList<>();

    public static void pushClip(int x, int y, int w, int h) {
        int x1 = x;
        int y1 = y + ClickGuiScreen.scrollOffset;
        int x2 = x + w;
        int y2 = y1 + h;

        if (!clips.isEmpty()) {
            int[] p = clips.get(clips.size() - 1);
            x1 = Math.max(x1, p[0]);
            y1 = Math.max(y1, p[1]);
            x2 = Math.min(x2, p[2]);
            y2 = Math.min(y2, p[3]);
        }

        clips.add(new int[]{x1, y1, x2, y2});
        applyClip();
    }

    public static void popClip() {
        if (!clips.isEmpty()) clips.remove(clips.size() - 1);
        if (clips.isEmpty()) {
            PlatformOpenGL._wglViewport(0, 0,  Minecraft.getMinecraft().displayWidth,  Minecraft.getMinecraft().displayHeight);
            setProjection(0,  Minecraft.getMinecraft().scaledResolution.getScaledWidth_double(), Minecraft.getMinecraft().scaledResolution.getScaledHeight_double(), 0);
        } else {
            applyClip();
        }
    }

    private static void applyClip() {
        int[] r = clips.get(clips.size() - 1);
        int w = r[2] - r[0];
        int h = r[3] - r[1];

        if (w <= 0 || h <= 0) {PlatformOpenGL._wglViewport(0, 0, 0, 0);
            return;
        }

        PlatformOpenGL._wglViewport(r[0] *Minecraft.getMinecraft().scaledResolution.getScaleFactor(), Minecraft.getMinecraft().displayHeight - r[3] *Minecraft.getMinecraft().scaledResolution.getScaleFactor(), w * Minecraft.getMinecraft().scaledResolution.getScaleFactor(), h * Minecraft.getMinecraft().scaledResolution.getScaleFactor());
        setProjection(r[0], r[2], r[3], r[1]);
    }

    private static void setProjection(double left, double right, double bottom, double top) {
        GlStateManager.matrixMode(0x1701);
        GlStateManager.loadIdentity();
        GlStateManager.ortho(left, right, bottom, top, 1000.0D, 3000.0D);
        GlStateManager.matrixMode(0x1700);
    }
}
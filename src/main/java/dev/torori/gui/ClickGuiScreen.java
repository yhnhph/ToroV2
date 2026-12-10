package dev.torori.gui;

import dev.torori.Category;
import dev.torori.Toro;
import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Component;
import dev.torori.gui.impl.BindButton;
import net.lax1dude.eaglercraft.KeyboardConstants;
import net.lax1dude.eaglercraft.Mouse;
import net.lax1dude.eaglercraft.opengl.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;
import java.util.ArrayList;

public class ClickGuiScreen extends GuiScreen {

    private final ArrayList<Frame> frames = new ArrayList<>();
    private int scrollOffset = 0;

    public ClickGuiScreen() {
        int x = 2;
        int y = 2;

        for (Category category : Category.values()) {
            Frame frame = new Frame(category);
            frame.setX(x);
            frame.setY(y);
            frames.add(frame);
            x += 101;
        }
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
        int my = mouseY - scrollOffset;

        for (Frame frame : frames) {
            for (Component comp : frame.getComponents()) {
                comp.mouseDragged(mouseX, my, clickedMouseButton);
            }
        }

        super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();

        int wheel = Mouse.getEventDWheel();

        if (wheel != 0) {
            scrollOffset += wheel > 0 ? 20 : -20;
            scrollOffset = Math.max(-1000, Math.min(0, scrollOffset));
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {

        int my = mouseY - scrollOffset;

        GlStateManager.pushMatrix();
        GlStateManager.translate(0, scrollOffset, 0);

        for (Frame frame : frames) {
            frame.updatePosition(mouseX, my);
            if (frame.isOpen()) {
                for (Component comp : frame.getComponents()) {
                    comp.updateComponent(mouseX, my);
                }
            }
            frame.renderFrame();
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        int my = mouseY - scrollOffset;

        for (Frame frame : frames) {
            if (frame.isWithinHeader(mouseX, my)) {
                if (mouseButton == 0) {
                    frame.setDrag(true);
                    frame.dragX = mouseX - frame.getX();
                    frame.dragY = my - frame.getY();
                } else if (mouseButton == 1) {
                    frame.setDrag(false);
                    frame.setOpen(!frame.isOpen());
                }
                continue;
            }

            if (frame.isOpen()) {
                for (Component comp : frame.getComponents()) {
                    comp.mouseClicked(mouseX, my, mouseButton);
                }
            }
        }

        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        if (BindButton.handleKey(keyCode)) {
            return;
        }

        if (keyCode == KeyboardConstants.KEY_ESCAPE) {
            mc.displayGuiScreen(null);
            ClickGuiFeature clickGui = Toro.featureManager.getFeature(ClickGuiFeature.class);
            if (clickGui != null) clickGui.toggle();
        }
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        int my = mouseY - scrollOffset;
        for (Frame frame : frames) {
            if (state == 0) frame.setDrag(false);
            for (Component comp : frame.getComponents()) {
                comp.mouseReleased(mouseX, my, state);
            }
        }
        super.mouseReleased(mouseX, mouseY, state);
    }

    @Override
    public void onGuiClosed() {
        BindButton.cancelWaiting();
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
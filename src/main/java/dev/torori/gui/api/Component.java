package dev.torori.gui.api;

public class Component {

    public static final int Height = 14;

    public void renderComponent() {}

    public void updateComponent(int mouseX, int mouseY) {}

    public void mouseClicked(int mouseX, int mouseY, int button) {}

    public void mouseDragged(int mouseX, int mouseY, int button) {}

    public void mouseReleased(int mouseX, int mouseY, int mouseButton) {}

    public void keyTyped(char typedChar, int key) {}

    public void setOff(int newOff) {}

    public int getParentHeight() {
        return 0;
    }

    public int getHeight() {
        return 0;
    }

    protected static boolean isHover(int mx, int my, int x, int y, int w) {
        return mx >= x && mx <= x + w && my >= y && my <= y + Component.Height;
    }
}
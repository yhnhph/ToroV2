package dev.torori.gui.api;

import dev.torori.feature.Feature;
import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.Frame;
import dev.torori.gui.impl.*;
import dev.torori.settings.Setting;
import dev.torori.settings.impl.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

import java.util.ArrayList;

public class Button extends Component {

    public final Feature feature;
    public final Frame parent;
    public int offset;
    private final ArrayList<Component> subcomponents = new ArrayList<>();

    public Button(Feature feature, Frame parent, int offset) {
        this.feature = feature;
        this.parent = parent;
        this.offset = offset;

        int opY = offset + Height;
        for (Setting<?> s : feature.settings) {
            Component c = null;

            if (s instanceof BooleanSetting bs) c = new BooleanButton(bs, this, opY);
            else if (s instanceof StringSetting ss) c = new StringButton(ss, this, opY);
            else if (s instanceof ModeSetting<?> ms) c = new ModeButton(ms, this, opY);
            else if (s instanceof BindSetting bind) c = new BindButton(bind, this, opY);
            else if (s instanceof DoubleSetting ns) c = new DoubleButton(ns, this, opY);
            else if (s instanceof ColorSetting cs) c = new ColorButton(cs, this, opY);

            if (c != null) {
                subcomponents.add(c);
                opY += c.getHeight();
            }
        }
    }

    public boolean isOpen() {
        return feature.opened;
    }

    @Override
    public void setOff(int newOff) {
        offset = newOff;
        int opY = offset + Height;
        for (Component comp : subcomponents) {
            comp.setOff(opY);
            opY += comp.getHeight();
        }
    }

    @Override
    public int getHeight() {
        int h = Height;
        if (isOpen()) {
            for (Component comp : subcomponents) h += comp.getHeight();
        }
        return h;
    }

    @Override
    public void renderComponent() {
        int x = parent.getX();
        int y = parent.getY() + offset;
        int w = parent.getWidth();

        if (feature.isEnabled()) {
            Gui.drawRect(x, y, x + w, y + Height, ClickGuiFeature.enabledColor.getSettingValue());
        }

        int textColor = feature.isEnabled() ? ClickGuiFeature.textColor.getSettingValue() : ClickGuiFeature.secondTextColor.getSettingValue();

        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(feature.getFeatureName(), x + 3, y + 4, textColor);
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(isOpen() ? "-" : "+", x + w - 10, y + 4, textColor);

        if (isOpen()) {
            for (Component comp : subcomponents) comp.renderComponent();
        }
    }

    @Override
    public void updateComponent(int mouseX, int mouseY) {
        if (isOpen()) {
            for (Component comp : subcomponents) comp.updateComponent(mouseX, mouseY);
        }
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (isHover(mouseX, mouseY, parent.getX(), parent.getY() + offset, parent.getWidth())) {
            if (button == 0) {
                feature.toggle();
            } else if (button == 1 && !subcomponents.isEmpty()) {
                feature.opened = !feature.opened;
                parent.refresh();
            }
            return;
        }

        if (isOpen()) {
            for (Component comp : subcomponents) comp.mouseClicked(mouseX, mouseY, button);
        }
    }

    @Override
    public void mouseDragged(int mouseX, int mouseY, int button) {
        for (Component comp : subcomponents) comp.mouseDragged(mouseX, mouseY, button);
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int mouseButton) {
        for (Component comp : subcomponents) comp.mouseReleased(mouseX, mouseY, mouseButton);
    }

    @Override
    public void keyTyped(char typedChar, int key) {
        for (Component comp : subcomponents) comp.keyTyped(typedChar, key);
    }
}
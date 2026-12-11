package dev.torori.gui.api;

import dev.torori.feature.Feature;
import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.DescriptionFrame;
import dev.torori.gui.Frame;
import dev.torori.gui.impl.*;
import dev.torori.settings.Setting;
import dev.torori.settings.impl.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

import javax.annotation.Nullable;
import java.util.ArrayList;

public class Button extends Component {

    public final Feature feature;
    public final Frame parent;
    public int offset;
    private float anim;        // 0 = closed / left aligned, 1 = open / centered
    private long last;
    private final ArrayList<Component> subcomponents = new ArrayList<>();

    public Button(Feature feature, Frame parent, int offset) {
        this.feature = feature;
        this.parent = parent;
        this.offset = offset;
        this.anim = feature.opened ? 1f : 0f;
        this.last = Minecraft.getSystemTime();

        int opY = offset + Height;
        for (Setting<?> s : feature.settings) {
            Component c = getC(s, opY);

            if (c != null) {
                subcomponents.add(c);
                opY += c.getHeight();
            }
        }
    }

    @Nullable
    private Component getC(Setting<?> s, int opY) {
        Component c = null;

        if (s instanceof BooleanSetting bs) c = new BooleanButton(bs, this, opY);
        else if (s instanceof ModeSetting<?> ms) c = new ModeButton(ms, this, opY);
        else if (s instanceof BindSetting bind) c = new BindButton(bind, this, opY);
        else if (s instanceof DoubleSetting ns) c = new DoubleButton(ns, this, opY);
        else if (s instanceof ColorSetting cs) c = new ColorButton(cs, this, opY);
        return c;
    }

    public boolean isOpen() {
        return feature.opened;
    }

    private float eased() {
        return anim * anim * (3f - 2f * anim);
    }

    private int childrenHeight() {
        int h = 0;
        for (Component comp : subcomponents) h += comp.getHeight();
        return h;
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
        if (anim <= 0f) return Height;
        return Height + Math.round(childrenHeight() * eased());
    }

    @Override
    public void renderComponent() {
        int x = parent.getX();
        int y = parent.getY() + offset;
        int w = parent.getWidth();

        if (feature.isEnabled()) {
            Gui.drawRect(x , y + 1, x + w, y + Height, ClickGuiFeature.enabledColor.getSettingValue());
        }

        float startX = x + 3;
        float endX = x + (w - Minecraft.getMinecraft().fontRendererObj.getStringWidth(feature.getFeatureName())) / 2f;
        float textX = startX + (endX - startX) * eased();

        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(feature.getFeatureName(), textX, y + 4, feature.isEnabled() ? ClickGuiFeature.textColor.getSettingValue() : ClickGuiFeature.secondTextColor.getSettingValue());

        if (anim > 0f && !subcomponents.isEmpty()) {
            pushClip(x, y + Height, w, getHeight() - Height);
            for (Component comp : subcomponents) comp.renderComponent();
            popClip();
        }
    }

    @Override
    public void updateComponent(int mouseX, int mouseY) {
        long now = Minecraft.getSystemTime();
        float dt = Math.min(now - last, 100L);
        last = now;

        int oldHeight = getHeight();
        float target = isOpen() ? 1f : 0f;
        float step = dt / 150f;

        if (anim < target) {
            anim = Math.min(target, anim + step);
        } else if (anim > target) {
            anim = Math.max(target, anim - step);
        }

        if (oldHeight != getHeight()) {
            parent.refresh();
        }

        if (anim > 0f) {
            for (Component comp : subcomponents) {
                comp.updateComponent(mouseX, mouseY);
            }
        }

        if (isHover(mouseX, mouseY, parent.getX(), parent.getY() + offset, parent.getWidth())) {
            DescriptionFrame.hovered = feature;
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
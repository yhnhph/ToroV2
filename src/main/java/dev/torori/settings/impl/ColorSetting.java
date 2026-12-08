
package dev.torori.settings.impl;

import dev.torori.settings.Setting;

public class ColorSetting extends Setting<Integer> {

    public ColorSetting(String name, int argb) {
        super(name, argb);
    }

    public float[] getHSB() {
        int color = getSettingValue();
        return rgbToHSB((color >> 16) & 0xFF, (color >> 8) & 0xFF, color & 0xFF);
    }

    public void setHSB(float hue, float saturation, float brightness) {
        setHSB(hue, saturation, brightness, getSettingValue() >>> 24);
    }

    public void setHSB(float hue, float saturation, float brightness, int alpha) {
        setValue((clamp(alpha, 0, 255) << 24) | hsbToRGB(hue, saturation, brightness));
    }

    public static float[] rgbToHSB(int red, int green, int blue) {
        float r = red / 255f, g = green / 255f, b = blue / 255f;
        float max = Math.max(r, Math.max(g, b));
        float min = Math.min(r, Math.min(g, b));
        float delta = max - min;

        float hue = 0f;
        float saturation = max == 0f ? 0f : delta / max;

        if (delta != 0f) {
            hue = max == r ? (g - b) / delta + (g < b ? 6f : 0f)
                    : max == g ? (b - r) / delta + 2f
                    : (r - g) / delta + 4f;

            hue /= 6f;
        }

        return new float[]{hue, saturation, max};
    }

    public static int hsbToRGB(float hue, float saturation, float brightness) {
        hue = clamp(hue, 0f, 1f);
        saturation = clamp(saturation, 0f, 1f);
        brightness = clamp(brightness, 0f, 1f);

        if (saturation == 0f) {
            int gray = toByte(brightness);
            return (gray << 16) | (gray << 8) | gray;
        }

        float h = (hue == 1f ? 0f : hue) * 6f;
        int sector = (int) h;
        float fraction = h - sector;

        float p = brightness * (1f - saturation);
        float q = brightness * (1f - saturation * fraction);
        float t = brightness * (1f - saturation * (1f - fraction));

        float r, g, b;

        switch (sector) {
            case 0 -> { r = brightness; g = t; b = p; }
            case 1 -> { r = q; g = brightness; b = p; }
            case 2 -> { r = p; g = brightness; b = t; }
            case 3 -> { r = p; g = q; b = brightness; }
            case 4 -> { r = t; g = p; b = brightness; }
            default -> { r = brightness; g = p; b = q; }
        }

        return (toByte(r) << 16) | (toByte(g) << 8) | toByte(b);
    }

    private static int toByte(float value) {
        return clamp(Math.round(value * 255f), 0, 255);
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}

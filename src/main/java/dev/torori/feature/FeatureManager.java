package dev.torori.feature;

import dev.torori.Category;
import dev.torori.event.Event;
import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.feature.impl.core.TestFeature;
import dev.torori.feature.impl.render.fullbright.FullBrightFeature;

import java.util.*;

public class FeatureManager {
    public final ArrayList<Feature> features = new ArrayList<>();

    public void init() {
        features.add(new ClickGuiFeature());
        // features.add(new TestFeature());
        features.add(new FullBrightFeature());
    }

    public ArrayList<Feature> getFeatures() {
        return features;
    }

    public <T extends Feature> T getFeature(Class<T> clarse) {
        for (Feature f : features) {
            if (clarse.isInstance(f)) return clarse.cast(f);
        }
        return null;
    }

    public ArrayList<Feature> getFeaturesByCategory(Category c) {
        ArrayList<Feature> list = new ArrayList<>();
        for (Feature f : features) {
            if (f.getFeatureCategory() == c) list.add(f);
        }
        return list;
    }

    public void onUpdate() {
        for (Feature feature : features) {
            if (feature.isEnabled()) {
                feature.onUpdate();
            }
        }
    }

    public void onRender3D() {
        for (Feature feature : features) {
            if (feature.isEnabled()) {
                feature.onRender3D();
            }
        }
    }

    public void onRender2D() {
        for (Feature feature : features) {
            if (feature.isEnabled()) {
                feature.onRender2D();
            }
        }
    }

    public void onEvent(Event e){
        for(Feature f : features){
            if(f.isEnabled()){
                f.onEvent(e);
            }
        }
    }
}   

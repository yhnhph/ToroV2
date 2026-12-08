package dev.torori.managers;

import dev.torori.Category;
import dev.torori.event.Event;
import dev.torori.feature.Feature;

import java.util.*;

public class FeatureManager {
    public final ArrayList<Feature> features = new ArrayList<>();

    public void init() {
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

    public void onEvent(Event e){
        for(Feature f : features){
            if(f.isEnabled()){
                f.onEvent(e);
            }
        }
    }
}   

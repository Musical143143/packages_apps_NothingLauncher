package com.nothing.launcher;

import android.graphics.drawable.Drawable;

public class AppItem {
    public String label;
    public String packageName;
    public Drawable icon;

    public AppItem(String label, String packageName, Drawable icon) {
        this.label = label;
        this.packageName = packageName;
        this.icon = icon;
    }
}

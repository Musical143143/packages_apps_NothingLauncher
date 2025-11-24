package com.nothing.launcher;

import java.util.List;

public class AppCategory {
    public String name;
    public List<AppItem> apps;

    public AppCategory(String name, List<AppItem> apps) {
        this.name = name;
        this.apps = apps;
    }
}

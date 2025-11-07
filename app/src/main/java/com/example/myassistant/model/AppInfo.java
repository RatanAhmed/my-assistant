package com.example.myassistant.model;

import android.graphics.drawable.Drawable;

public class AppInfo {
    private String name;
    private String packageName;
    private Drawable icon;
    private long limitMillis; // timer limit in milliseconds

    public AppInfo(String name, String packageName, Drawable icon) {
        this.name = name;
        this.packageName = packageName;
        this.icon = icon;
        this.limitMillis = 5 * 60 * 1000; // default 5 min
    }

    public String getName() { return name; }
    public String getPackageName() { return packageName; }
    public Drawable getIcon() { return icon; }
    public long getLimitMillis() { return limitMillis; }

    public void setLimitMillis(long limitMillis) { this.limitMillis = limitMillis; }
}
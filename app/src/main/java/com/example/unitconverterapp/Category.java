package com.example.unitconverterapp;

public class Category {
    public final String name;
    public final String icon;
    public final String description;
    public final int color;
    public final int bgColor;
    public final String[] units;

    public Category(String name, String icon, String description, int color, int bgColor, String[] units) {
        this.name = name;
        this.icon = icon;
        this.description = description;
        this.color = color;
        this.bgColor = bgColor;
        this.units = units;
    }
}

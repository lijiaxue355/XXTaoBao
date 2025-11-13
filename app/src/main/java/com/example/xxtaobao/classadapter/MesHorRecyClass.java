package com.example.xxtaobao.classadapter;

import android.graphics.Color;

public class MesHorRecyClass {
    private int img;
    private String name;
    private String color;

    public MesHorRecyClass(String color, int img, String name) {
        this.color = color;
        this.img = img;
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public int getImg() {
        return img;
    }

    public String getName() {
        return name;
    }
}

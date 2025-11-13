package com.example.xxtaobao.classadapter;

public class MesVerRecyClass {
    private int img;
    private String name;

    private String mes;
    private String time;
    private int count;

    public MesVerRecyClass(int count, int img, String mes, String name, String time) {
        this.count = count;
        this.img = img;
        this.mes = mes;
        this.name = name;
        this.time = time;
    }

    public int getCount() {
        return count;
    }

    public String getMes() {
        return mes;
    }

    public String getTime() {
        return time;
    }

    public int getImg() {
        return img;
    }

    public String getName() {
        return name;
    }
}

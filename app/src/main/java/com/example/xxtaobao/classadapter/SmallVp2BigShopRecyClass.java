package com.example.xxtaobao.classadapter;

import java.util.Objects;

public class SmallVp2BigShopRecyClass {
    int img;
    String mes;
    String jiage;

    public SmallVp2BigShopRecyClass(int img, String jiage, String mes) {
        this.img = img;
        this.jiage = jiage;
        this.mes = mes;
    }

    public int getImg() {
        return img;
    }

    public void setImg(int img) {
        this.img = img;
    }

    public String getJiage() {
        return jiage;
    }

    public void setJiage(String jiage) {
        this.jiage = jiage;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SmallVp2BigShopRecyClass that = (SmallVp2BigShopRecyClass) o;
        return img == that.img && Objects.equals(mes, that.mes) && Objects.equals(jiage, that.jiage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(img, mes, jiage);
    }
}

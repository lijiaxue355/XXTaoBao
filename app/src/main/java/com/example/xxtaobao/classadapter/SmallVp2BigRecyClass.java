package com.example.xxtaobao.classadapter;

import android.widget.ImageView;

import java.util.Objects;

public class SmallVp2BigRecyClass {
    int image_title;
    boolean isskycat;
    String maintext;
    boolean isdescription;
    String description;
    String money;
    boolean isdazhe;
    String count;
    String dianpu;
   String kuanshi;
    public SmallVp2BigRecyClass(String count, String description, int image_title, boolean isdazhe, boolean isdescription,
                                boolean isskycat, String maintext, String money,String dianpu,String promes) {
        this.count = count;
        this.description = description;
        this.image_title = image_title;
        this.isdazhe = isdazhe;
        this.isdescription = isdescription;
        this.isskycat = isskycat;
        this.maintext = maintext;
        this.money = money;
        this.dianpu = dianpu;
        this.kuanshi = promes;
    }

    public String getKuanshi() {
        return kuanshi;
    }

    public void setKuanshi(String kuanshi) {
        this.kuanshi = kuanshi;
    }

    public String getDianpu() {
        return dianpu;
    }

    public void setDianpu(String dianpu) {
        this.dianpu = dianpu;
    }

    public boolean isIsdazhe() {
        return isdazhe;
    }

    public void setIsdazhe(boolean isdazhe) {
        this.isdazhe = isdazhe;
    }

    public boolean isIsdescription() {
        return isdescription;
    }

    public void setIsdescription(boolean isdescription) {
        this.isdescription = isdescription;
    }

    public boolean isIsskycat() {
        return isskycat;
    }

    public void setIsskycat(boolean isskycat) {
        this.isskycat = isskycat;
    }

    public String getCount() {
        return count;
    }

    public void setCount(String count) {
        this.count = count;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getImage_title() {
        return image_title;
    }

    public void setImage_title(int image_title) {
        this.image_title = image_title;
    }

    public String getMaintext() {
        return maintext;
    }

    public void setMaintext(String maintext) {
        this.maintext = maintext;
    }

    public String getMoney() {
        return money;
    }

    public void setMoney(String money) {
        this.money = money;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SmallVp2BigRecyClass that = (SmallVp2BigRecyClass) o;
        return image_title == that.image_title && isskycat == that.isskycat && isdescription == that.isdescription && isdazhe == that.isdazhe && Objects.equals(maintext, that.maintext) && Objects.equals(description, that.description) && Objects.equals(money, that.money) && Objects.equals(count, that.count) && Objects.equals(dianpu, that.dianpu) && Objects.equals(kuanshi, that.kuanshi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(image_title, isskycat, maintext, isdescription, description, money, isdazhe, count, dianpu, kuanshi);
    }
}

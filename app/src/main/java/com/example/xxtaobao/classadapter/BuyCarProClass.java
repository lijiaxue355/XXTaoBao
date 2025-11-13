package com.example.xxtaobao.classadapter;

public class BuyCarProClass {
    private String promes;
    private int id;
    boolean ischecked;
    SmallVp2BigRecyClass smallVp2BigRecyClass;

    public BuyCarProClass(int id, boolean ischecked, String promes, SmallVp2BigRecyClass smallVp2BigRecyClass) {
        this.id = id;
        this.ischecked = ischecked;
        this.promes = promes;
        this.smallVp2BigRecyClass = smallVp2BigRecyClass;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIschecked(boolean ischecked) {
        this.ischecked = ischecked;
    }

    public void setPromes(String promes) {
        this.promes = promes;
    }

    public void setSmallVp2BigRecyClass(SmallVp2BigRecyClass smallVp2BigRecyClass) {
        this.smallVp2BigRecyClass = smallVp2BigRecyClass;
    }

    public int getId() {
        return id;
    }

    public boolean isIschecked() {
        return ischecked;
    }

    public String getPromes() {
        return promes;
    }

    public SmallVp2BigRecyClass getSmallVp2BigRecyClass() {
        return smallVp2BigRecyClass;
    }
}

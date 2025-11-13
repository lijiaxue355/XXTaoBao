package com.example.xxtaobao.classadapter;

import java.util.List;

public class BuyCarShopClass {
    private int id;
    private String shopName;
    private boolean isChecked;
    private List<BuyCarProClass> list;

    public BuyCarShopClass(int id, boolean isChecked, List<BuyCarProClass> list, String shopName) {
        this.id = id;
        this.isChecked = isChecked;
        this.list = list;
        this.shopName = shopName;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public void setList(List<BuyCarProClass> list) {
        this.list = list;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public int getId() {
        return id;
    }

    public boolean isChecked() {
        return isChecked;
    }

    public List<BuyCarProClass> getList() {
        return list;
    }

    public String getShopName() {
        return shopName;
    }
}

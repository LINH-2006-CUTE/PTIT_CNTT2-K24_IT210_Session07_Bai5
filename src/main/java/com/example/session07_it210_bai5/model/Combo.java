package com.example.session07_it210_bai5.model;

import java.util.List;

public class Combo {
    private String comboName;
    private List<String> itemList;


    public Combo(String comboName, List<String> itemList) {
        this.comboName = comboName;
        this.itemList = itemList;
    }

    public String getComboName() {
        return comboName;
    }

    public void setComboName(String comboName) {
        this.comboName = comboName;
    }

    public List<String> getItemList() {
        return itemList;
    }

    public void setItemList(List<String> itemList) {
        this.itemList = itemList;
    }
}
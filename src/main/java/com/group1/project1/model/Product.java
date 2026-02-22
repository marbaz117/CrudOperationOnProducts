package com.group1.project1.model;

public class Product {
    private int prodId;
    private String proName;
    private int proPrice;
    public int getProdId() {
        return prodId;
    }
    public void setProdId(int prodId) {
        this.prodId = prodId;
    }
    public Product(int prodId, String proName, int proPrice) {
        this.prodId = prodId;
        this.proName = proName;
        this.proPrice = proPrice;
    }
    public String getProName() {
        return proName;
    }
    public void setProName(String proName) {
        this.proName = proName;
    }
    public int getProPrice() {
        return proPrice;
    }
    public void setProPrice(int proPrice) {
        this.proPrice = proPrice;
    }


}

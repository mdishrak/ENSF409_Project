package edu.ucalgary.oop.model;

public class Manufacturer {
    private String manuId;
    private String name;
    private String phone;
    private String province;

    public Manufacturer(String manuId, String name, String phone, String province) {
        this.manuId = manuId;
        this.name = name;
        this.phone = phone;
        this.province = province;
    }

    // Getters and setters for the Manufacturer properties
    public String getManuId() {
        return manuId;
    }

    public void setManuId(String manuId) {
        this.manuId = manuId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    // ... Additional methods, like toString(), equals(), and hashCode() ...
}

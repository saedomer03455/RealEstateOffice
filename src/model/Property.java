/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * يمثل العقار: العنوان، النوع، المساحة، السعر، الحالة، الموقع.
 * يطبّق الواجهة Reportable.
 * @author Saed
 */
public class Property  implements Reportable {
    private int id;
    private String address;
    private String type;
    private double area;
    private double price;
    private String status;
    private String location;
    private int viewingsCount;
    private int agentId;

    public void setId(int id) {
        this.id = id;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setViewingsCount(int viewingsCount) {
        this.viewingsCount = viewingsCount;
    }

    public void setAgentId(int agentId) {
        this.agentId = agentId;
    }
    

    public int getId() {
        return id;
    }

    public String getLocation() {
        return location;
    }

    public String getAddress() {
        return address;
    }

    public String getType() {
        return type;
    }

    public double getArea() {
        return area;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public int getViewingsCount() {
        return viewingsCount;
    }

    public int getAgentId() {
        return agentId;
    }
    

    public Property(int id, String address, String type, double area, double price, String status,String location,int viewingsCount,int agentId) {
        this.id = id;
        this.address = address;
        this.type = type;
        this.area = area;
        this.price = price;
        this.status = status;
        this.location = location;
        this.viewingsCount=viewingsCount;
        this.agentId = agentId;
        
    }
    @Override
public String getSummary() {
    return "عقار رقم " + id + " - " + type + " - " + address + " - " + status + " - السعر: " + price;
}
    
}

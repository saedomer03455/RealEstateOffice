/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * يمثل الوكيل العقاري اللي يتابع العقارات والمعاينات والعقود.
 * يورث من User.
 * @author Saed
 */
public class Agent extends User{
    private String licenseNumber;

    public Agent(String licenseNumber, int id, String name, String phone, String email) {
        super(id, name, phone, email);
        this.licenseNumber = licenseNumber;
    }
    public Agent(int id, String name, String phone, String email) {
    super(id, name, phone, email);
}

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
    
    @Override
public String getRoleName() {
    return "وكيل";
}
}

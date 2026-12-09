/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * الكلاس الأب لكل الأشخاص في النظام (وكيل، مدير، موظف، عميل).
 * كلاس abstract، فما ينفعش ناخذوا منه object مباشرة.
 *
 * @author Saed
 */
public abstract class User {
    private int id;
    private String name;
    private String phone;
    private String email;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public User(int id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
    /**
 * ترجّع صفة الشخص في النظام.
 * كل كلاس ابن يكتبها بطريقته (Overriding).
 *
 * @return صفة الشخص مثل: وكيل، مدير، موظف، عميل
 */
    public abstract String getRoleName();
    
}

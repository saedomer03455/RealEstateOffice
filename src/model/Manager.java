/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * يمثل مدير المكتب. يورث من User.
 * @author Saed
 */
public class Manager extends User{
    private String department;

    public Manager(String department, int id, String name, String phone, String email) {
        super(id, name, phone, email);
        this.department = department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }
    @Override
public String getRoleName() {
    return "مدير";
}
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * يمثل موظف المكتب. يورث من User.
 * @author Saed
 */
public class Employee extends User {

    public Employee(int id, String name, String phone, String email) {
        super(id, name, phone, email);
    }
    
    @Override
public String getRoleName() {
    return "موظف";
}
}

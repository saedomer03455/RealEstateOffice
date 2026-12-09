/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * يمثل العميل (بائع، مشتري، مستأجر، مؤجر). يورث من User.
 * @author Saed
 */
public class Client extends User {
    private String clientType;
    private String address;

    public Client(String clientType, int id, String name, String phone, String email,String address) {
        super(id, name, phone, email);
        this.clientType = clientType;
        this.address=address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    public String getAddress() {
        return address;
    }

    public String getClientType() {
        return clientType;
    }
    @Override
public String getRoleName() {
    return "عميل";
}
}

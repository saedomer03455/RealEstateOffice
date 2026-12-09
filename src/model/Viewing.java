/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * يمثل حجز معاينة لعقار من طرف عميل مع وكيل.
 * @author Saed
 */
public class Viewing {
    private int viewingId;
    private int propertyId;
    private int clientId;
    private String date;
    private String status;
    private int agentId;

    public Viewing(int viewingId, int propertyId, int clientId, String date,String status,int agentId) {
        this.viewingId = viewingId;
        this.propertyId = propertyId;
        this.clientId = clientId;
        this.date = date;
        this.status =status;
        this.agentId = agentId;
    }

    public void setViewingId(int viewingId) {
        this.viewingId = viewingId;
    }

    public void setPropertyId(int propertyId) {
        this.propertyId = propertyId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAgentId(int agentId) {
        this.agentId = agentId;
    }
    

    public int getViewingId() {
        return viewingId;
    }

    public int getPropertyId() {
        return propertyId;
    }

    public int getClientId() {
        return clientId;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public int getAgentId() {
        return agentId;
    }
    
    
    
}

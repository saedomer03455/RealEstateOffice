/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * يمثل عقد بيع أو إيجار، فيه المبلغ والعمولة.
 * يطبّق الواجهة Reportable.
 * @author Saed
 */
public class Contract implements Reportable {
    private int contractId;
    private int propertyId;
    private int clientId;
    private int agentId;
    private String date;
    private double amount;
    private String type;
    private double commission;

    public Contract(int contractId, int propertyId, int clientId, int agentId, String date, double amount,String type,double commission) {
        this.contractId = contractId;
        this.propertyId = propertyId;
        this.clientId = clientId;
        this.agentId = agentId;
        this.date = date;
        this.amount = amount;
        this.type=type;
        this.commission=commission;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }

    public String getType() {
        return type;
    }

    public double getCommission() {
        return commission;
    }

    public void setContractId(int contractId) {
        this.contractId = contractId;
    }

    public void setPropertyId(int propertyId) {
        this.propertyId = propertyId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public void setAgentId(int agentId) {
        this.agentId = agentId;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getContractId() {
        return contractId;
    }

    public int getPropertyId() {
        return propertyId;
    }

    public int getClientId() {
        return clientId;
    }

    public int getAgentId() {
        return agentId;
    }

    public String getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }
    
   @Override
public String getSummary() {
    return "عقد رقم " + contractId + " - " + type + " - عقار " + propertyId + " - عميل " + clientId + " - المبلغ: " + amount;
} 
}

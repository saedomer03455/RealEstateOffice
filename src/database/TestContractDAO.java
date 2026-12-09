/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import model.Contract;
/**
 * كلاس تجربة للتأكد أن ContractDAO يخدم صح مع قاعدة البيانات.
 * @author Saed
 */
public class TestContractDAO {
    public static void main(String[] args) {
        ContractDAO dao = new ContractDAO();
        java.util.List<Contract> list = dao.getAllContracts();
System.out.println("count = " + list.size());
for (Contract c : list) {
    System.out.println(c.getContractId() + " - " + c.getPropertyId() + " - " + c.getDate() + " - " + c.getAmount() + " - " + c.getType());
}
    }
   
}

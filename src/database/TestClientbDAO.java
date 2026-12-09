/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import model.Client;
import java.util.List;
/**
 * كلاس تجربة للتأكد أن ClientDAO يخدم صح مع قاعدة البيانات.
 * @author Saed
 */
public class TestClientbDAO {
    public static void main(String[]args){
        ClientDAO dao = new ClientDAO();
        List<Client> clients = dao.getAllClients();
        System.out.println("count ="+clients.size());
        for(Client c:clients)
            System.out.println(c.getId()+" - "+c.getName()+" - "+c.getClientType());
    }
    
}



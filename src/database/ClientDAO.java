/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;
import model.Client;
/**
 * عمليات قاعدة البيانات على جدول العملاء (clients):
 * إضافة، عرض، تعديل، حذف.
 * @author Saed
 */
public class ClientDAO{
    public void save(Client client){
        String sql = "INSERT INTO clients(client_type,name,phone,email,address)VALUES (?,?,?,?,?)";
        try(Connection conn =DBConnection.getConnection();PreparedStatement stmt = conn.prepareStatement(sql)){
           stmt.setString(1, client.getClientType());
            stmt.setString(2, client.getName());
          stmt.setString(3, client.getPhone());
          stmt.setString(4,client.getEmail());
          stmt.setString(5, client.getAddress());
          stmt.executeUpdate();
        }        catch(Exception e){
            e.printStackTrace();
        }
    }
        public List<Client>getAllClients(){
            
          List<Client> clients= new ArrayList<>();
          String sql = "SELECT *FROM clients";
          try(Connection conn = DBConnection.getConnection();
                  PreparedStatement stmt = conn.prepareStatement(sql);
                  ResultSet rs = stmt.executeQuery()){
              while(rs.next()){
                      Client client = new Client(rs.getString("client_type"),
                              rs.getInt("id"),
                              rs.getString("name"),
                              rs.getString("phone"),
                              rs.getString("email"),
                              rs.getString("address"));
                      clients.add(client);
                  
                  }
              
          }catch(Exception e){
                          e.printStackTrace();
          }  
          return clients;
        }
        public void delete(int id) {
    String sql = "DELETE FROM clients WHERE id = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
        public void update(Client client) {
    String sql = "UPDATE clients SET client_type=?, name=?, phone=?, email=?, address=? WHERE id=?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, client.getClientType());
        ps.setString(2, client.getName());
        ps.setString(3, client.getPhone());
        ps.setString(4, client.getEmail());
        ps.setString(5, client.getAddress());
        ps.setInt(6, client.getId());
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

}


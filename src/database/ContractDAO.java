/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Contract;

/**
 * عمليات قاعدة البيانات على جدول العقود (contracts):
 * إضافة، عرض، تعديل، حذف.
 * @author Saed
 */
public class ContractDAO {
    

    public void save(Contract contract) {
        String sql = "INSERT INTO contracts(property_id, client_id, agent_id, contract_date, amount, type, commission) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, contract.getPropertyId());
            stmt.setInt(2, contract.getClientId());
            stmt.setInt(3, contract.getAgentId());
            stmt.setString(4, contract.getDate());
            stmt.setDouble(5, contract.getAmount());
            stmt.setString(6, contract.getType());
            stmt.setDouble(7, contract.getCommission());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
public List<Contract> getAllContracts() {
    List<Contract> contracts = new ArrayList<>();
    String sql = "SELECT * FROM contracts";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
            Contract c = new Contract(
                rs.getInt("id"),
                rs.getInt("property_id"),
                rs.getInt("client_id"),
                rs.getInt("agent_id"),
                rs.getString("contract_date"),
                rs.getDouble("amount"),
                rs.getString("type"),
                rs.getDouble("commission"));
            contracts.add(c);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return contracts;
}
public void delete(int id) {
    String sql = "DELETE FROM contracts WHERE id = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void update(Contract c) {
    String sql = "UPDATE contracts SET property_id=?, client_id=?, agent_id=?, contract_date=?, amount=?, type=?, commission=? WHERE id=?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, c.getPropertyId());
        ps.setInt(2, c.getClientId());
        ps.setInt(3, c.getAgentId());
        ps.setString(4, c.getDate());
        ps.setDouble(5, c.getAmount());
        ps.setString(6, c.getType());
        ps.setDouble(7, c.getCommission());
        ps.setInt(8, c.getContractId());
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}

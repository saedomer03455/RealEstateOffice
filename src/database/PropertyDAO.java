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
import model.Property;

/**
 * عمليات قاعدة البيانات على جدول العقارات (properties):
 * إضافة، عرض، تعديل، حذف، وتغيير حالة العقار.
 * @author Saed
 */
public class PropertyDAO {
    public void save(Property property) {
    String sql = "INSERT INTO properties(address, type, area, price, status, location, viewings_count, agent_id) VALUES (?,?,?,?,?,?,?,?)";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, property.getAddress());
        stmt.setString(2, property.getType());
        stmt.setDouble(3, property.getArea());
        stmt.setDouble(4, property.getPrice());
        stmt.setString(5, property.getStatus());
        stmt.setString(6, property.getLocation());
        stmt.setInt(7, property.getViewingsCount());
        stmt.setInt(8, property.getAgentId());
        stmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
    }
    public List<Property> getAllProperties() {
    List<Property> properties = new ArrayList<>();
    String sql = "SELECT * FROM properties";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
            Property p = new Property(
                rs.getInt("id"),
                rs.getString("address"),
                rs.getString("type"),
                rs.getDouble("area"),
                rs.getDouble("price"),
                rs.getString("status"),
                rs.getString("location"),
                rs.getInt("viewings_count"),
                rs.getInt("agent_id"));
            properties.add(p);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return properties;
}
    public void delete(int id) {
    String sql = "DELETE FROM properties WHERE id = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void update(Property p) {
    String sql = "UPDATE properties SET address=?, type=?, area=?, price=?, status=?, location=?, agent_id=? WHERE id=?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, p.getAddress());
        ps.setString(2, p.getType());
        ps.setDouble(3, p.getArea());
        ps.setDouble(4, p.getPrice());
        ps.setString(5, p.getStatus());
        ps.setString(6, p.getLocation());
        ps.setInt(7, p.getAgentId());
        ps.setInt(8, p.getId());
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
public void updateStatus(int propertyId, String status) {
    String sql = "UPDATE properties SET status = ? WHERE id = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, status);
        ps.setInt(2, propertyId);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
public void incrementViewings(int propertyId) {
    String sql = "UPDATE properties SET viewings_count = viewings_count + 1 WHERE id = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, propertyId);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}

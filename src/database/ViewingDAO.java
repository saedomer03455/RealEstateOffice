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
import model.Viewing;

/**
 * عمليات قاعدة البيانات على جدول المعاينات (viewings):
 * إضافة، عرض، تعديل، حذف.
 * @author Saed
 */
public class ViewingDAO {
    public void save(Viewing viewing) {
    String sql = "INSERT INTO viewings(property_id, client_id, agent_id, viewing_date, status) VALUES (?,?,?,?,?)";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, viewing.getPropertyId());
        stmt.setInt(2, viewing.getClientId());
        stmt.setInt(3, viewing.getAgentId());
        stmt.setString(4, viewing.getDate());
        stmt.setString(5, viewing.getStatus());
        stmt.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
    }
    public List<Viewing> getAllViewings() {
    List<Viewing> viewings = new ArrayList<>();
    String sql = "SELECT * FROM viewings";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
            Viewing v = new Viewing(
                rs.getInt("id"),
                rs.getInt("property_id"),
                rs.getInt("client_id"),
                rs.getString("viewing_date"),
                rs.getString("status"),
                rs.getInt("agent_id"));
            viewings.add(v);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return viewings;
}
    public void delete(int id) {
    String sql = "DELETE FROM viewings WHERE id = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void update(Viewing v) {
    String sql = "UPDATE viewings SET property_id=?, client_id=?, viewing_date=?, status=? WHERE id=?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, v.getPropertyId());
        ps.setInt(2, v.getClientId());
        ps.setString(3, v.getDate());
        ps.setString(4, v.getStatus());
        ps.setInt(5, v.getViewingId());
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
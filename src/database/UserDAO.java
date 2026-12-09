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
import model.User;

/**
 * عمليات قاعدة البيانات على جدول المستخدمين (users):
 * إضافة الوكلاء، عرضهم، تعديلهم، وحذفهم.
 * @author Saed
 */
public class UserDAO {
    public void save(User user, String role) {
        String sql = "INSERT INTO users(name, phone, email, role) VALUES (?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getPhone());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, role);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
public List<User> getAllUsers() {
    List<User> users = new ArrayList<>();
    String sql = "SELECT * FROM users";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
            User u = new model.Agent(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("phone"),
                rs.getString("email"));
            users.add(u);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return users;
}
public List<User> getAgents() {
    List<User> list = new ArrayList<>();
    String sql = "SELECT * FROM users WHERE role = 'Agent'";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            list.add(new model.Agent(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("phone"),
                rs.getString("email")
            ));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
public void update(User u) {
    String sql = "UPDATE users SET name=?, phone=?, email=? WHERE id=?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, u.getName());
        ps.setString(2, u.getPhone());
        ps.setString(3, u.getEmail());
        ps.setInt(4, u.getId());
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void delete(int id) {
    String sql = "DELETE FROM users WHERE id=?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}

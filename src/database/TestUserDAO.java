/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import model.User;
import java.util.List;
/**
 * كلاس تجربة للتأكد أن UserDAO يخدم صح مع قاعدة البيانات.
 * @author Saed
 */
public class TestUserDAO {
    public static void main(String[] args) {
 UserDAO dao = new UserDAO();
List<User> list = dao.getAllUsers();
System.out.println("count = " + list.size());
for (User u : list) {
    System.out.println(u.getId() + " - " + u.getName());
}

    }

    
}

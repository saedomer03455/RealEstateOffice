/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import model.Property;

/**
 * كلاس تجربة للتأكد أن PropertyDAO يخدم صح مع قاعدة البيانات.
 * @author Saed
 */
public class TestPropertyDAO {
    public static void main(String[]args){
    PropertyDAO dao =new PropertyDAO();
    java.util.List<Property> list = dao.getAllProperties();
    System.out.println("count = " + list.size());
    for (Property p : list) {
    System.out.println(p.getId() + " - " + p.getAddress() + " - " + p.getType());
}
    
}
}

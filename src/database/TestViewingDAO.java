/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import model.Viewing;
/**
 *
 * @author pc-world
 */
public class TestViewingDAO {
    public static void main(String[] args) {
        ViewingDAO dao = new ViewingDAO();
        java.util.List<Viewing> list = dao.getAllViewings();
System.out.println("count = " + list.size());
for (Viewing v : list) {
    System.out.println(v.getViewingId() + " - " + v.getPropertyId() + " - " + v.getDate() + " - " + v.getStatus());
}
    }

}

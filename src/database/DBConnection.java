/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.Connection;
import java.sql.DriverManager;
/**
 * مسؤول عن الاتصال بقاعدة البيانات MySQL (real_estate_db).
 * @author Saed
 */
public class DBConnection {
  private static final String URL ="jdbc:mysql://localhost:3306/real_estate_db";
private static final String USER = "root";
private static final String PASSWORD="1234";
public static Connection getConnection()
        throws Exception{
    return DriverManager.getConnection(URL,USER,PASSWORD);
}
}

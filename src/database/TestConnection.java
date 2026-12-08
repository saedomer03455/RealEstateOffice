/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

/**
 *
 * @author pc-world
 */
public class TestConnection {
    public static void main(String []args){
        try{
            DBConnection.getConnection();
                    System.out.println("con succ");

        }
        catch(Exception e){
            System.out.println("con failed"+e.getMessage());
        }
    }
    
}

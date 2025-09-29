/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enterprise_projects.event_management.dao;

import enterprise_projects.event_management.model.Users;
import java.sql.Connection;
import java.sql.PreparedStatement;
import org.mindrot.jbcrypt.BCrypt;



/**
 *
 * @author serog
 */
public class UserDao {
    private Connection conn;

    public UserDao(Connection conn) {
        this.conn = conn;
    }
    
    public boolean saveUser(Users users){
       boolean success = false;
       String rawPassword = users.getPassword(); // or however you get it
       String hashedPassword = BCrypt.hashpw(rawPassword, BCrypt.gensalt());

       
           
           try{
               String sql = "INSERT INTO users(name,email,cell,password,role) VALUES(?,?,?,?,?)";
               PreparedStatement ps = conn.prepareStatement(sql);
               ps.setString(1, users.getName());
               ps.setString(2, users.getEmail());
               ps.setInt(3, users.getCell());
               ps.setString(4, hashedPassword);
               ps.setString(5, users.getRole());
               
               int rowsAffected = ps.executeUpdate();
               success = rowsAffected > 0;
           }
           
           
          
       catch (Exception e) {
           e.printStackTrace();
       }
       return success;
 
    
    
    
    
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enterprise_projects.event_management.util;

import jakarta.jms.Connection;
import java.sql.DriverManager;

/**
 *
 * @author serog
 */
public class Database {
    private static String jdbcURL = "jdbc:mysql://localhost:3306/event_management";
    private static String jdbcUsername = "root";
    private static String jdbcPassword = "Ponagalo@99";
    
    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return (Connection) DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    
    
    
    }
    
}

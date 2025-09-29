/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enterprise_projects.event_management.dao;

import enterprise_projects.event_management.model.Event;
import jakarta.jms.Connection;
import java.sql.*;
import java.sql.PreparedStatement;

/**
 *
 * @author serog
 */
public class EventDao {
   private Connection conn;

    public EventDao(Connection conn) {
        this.conn = conn;
    }
   
   public boolean saveEvent(Event event){
       boolean success = false;
       try {
               String sql = "INSERT INTO events(event_name,event_date,location,ticket_price,number_of_tickets,description,event_time) VALUES(?,?,?,?,?,?,?)";
               PreparedStatement ps = conn.prepareStatement(sql);
               ps.setString(1, event.getEvent_name());
               //Converting String to java.sql.date
               Date sqlDate = Date.valueOf(event.getEvent_date());
               ps.setDate(2, sqlDate);
               ps.setString(3, event.getLocation());
               ps.setDouble(4,event.getTicket_price());
               ps.setInt(5,event.getNumber_of_tickets());
               //Converting String to java.sql.time
               Time sqlTime = Time.valueOf(event.getEvent_time());
               ps.setTime(6,sqlTime);
               
               int rowsAffected = ps.executeUpdate();
               success = rowsAffected > 0;
           }
           
           
          
       catch (Exception e) {
           e.printStackTrace();
       }
       return success;
   
   }
    
    
}

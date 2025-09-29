/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enterprise_projects.event_management.model;

/**
 *
 * @author serog
 */
public class Event {
    private int id;
    private String event_name;
    private String event_date;
    private String location;
    private double ticket_price;
    private int number_of_tickets;
    private String description;
    private String event_time;

    public Event(int id,String event_name, String event_date, String location,double ticket_price,int number_of_tickets,String description,String event_time) {
        this.id = id;
        this.event_name = event_name;
        this.event_date = event_date;
        this.location = location;
        this.ticket_price = ticket_price;
        this.number_of_tickets = number_of_tickets;
        this.description = description;
        this.event_time = event_time;
    }

    public double getTicket_price() {
        return ticket_price;
    }

    public void setTicket_price(double ticket_price) {
        this.ticket_price = ticket_price;
    }

    public int getNumber_of_tickets() {
        return number_of_tickets;
    }

    public void setNumber_of_tickets(int number_of_tickets) {
        this.number_of_tickets = number_of_tickets;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEvent_name() {
        return event_name;
    }

    public void setEvent_name(String event_name) {
        this.event_name = event_name;
    }

    public String getEvent_date() {
        return event_date;
    }

    public void setEvent_date(String event_date) {
        this.event_date = event_date;
    }

    public String getLocation() {
        return location;
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }

    public void setEvent_time(String event_time) {
        this.event_time = event_time;
    }

    public String getEvent_time() {
         return event_time;        
    }
    
   
    
    
}

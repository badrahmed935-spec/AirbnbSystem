/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Notification;

/**
 *
 * @author Ali Gaber
 */
public class Event {
    private EventType type;
    private String recepientId;
    private String message;
    
    public Event(EventType type, String recepientId, String message){
        this.recepientId = recepientId;
        this.type = type;
        this.message = message;
    }

    public EventType getType() {
        return type;
    }

    public String getRecepientId() {
        return recepientId;
    }

    public String getMessage() {
        return message;
    }
    
    
}

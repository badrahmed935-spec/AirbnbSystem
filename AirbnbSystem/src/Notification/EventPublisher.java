/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Notification;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ali Gaber
 */
public class EventPublisher {
    private List<Observer> observers = new ArrayList<>();
    
    public void attach(Observer o){
        observers.add(o);
    }
    public void detach(Observer o){
        observers.remove(o);
    }
    
    public void publish(Event event){
        try{
            for(Observer o: observers){
                o.update(event);
            }
        }catch(RuntimeException  e){
            System.out.println("There is error in sending this notification" + e);
        }
    }
}

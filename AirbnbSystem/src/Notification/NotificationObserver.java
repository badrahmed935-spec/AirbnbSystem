/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Notification;


/**
 *
 * @author Ali Gaber
 */
public class NotificationObserver implements Observer{
    private Channel channel;

    public NotificationObserver(Channel channel) {
        this.channel = channel;
    }

    @Override
    public void update(Event event) {
        new Notification(event.getRecepientId(), event.getMessage(), channel).send();
    }
    
}

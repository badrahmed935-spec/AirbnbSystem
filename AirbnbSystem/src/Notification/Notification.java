/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Notification;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 *
 * @author Ali Gaber
 */

public class Notification {
    private String id;
    private String recipientId;
    private String message;
    private Channel channel;
    private LocalDateTime sentAt;

    public Notification(String recipientId, String message, Channel channel) {
        this.id = "Notification" + UUID.randomUUID();
        this.recipientId = recipientId;
        this.message = message;
        this.channel = channel;
    }
    
    public void send(){
        this.sentAt = LocalDateTime.now();
    }
}

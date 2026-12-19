/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airbnbsystem.Property;

import java.util.UUID;

/**
 *
 * @author Ali Gaber
 */
public class Lease {
    private String id;
    private LeaseStatus status;
    private String tenantId;
    private String propertyID;
    
    public Lease(String tenantId, String propertyID){
        this.id = "Lease" + UUID.randomUUID();
        this.status = LeaseStatus.ACTIVE;
        this.propertyID = propertyID;
        this.tenantId = tenantId;
    }
    public String getId(){
        return id;
    }
    public boolean isActive(){
        return status == LeaseStatus.ACTIVE;
    }

    public LeaseStatus getStatus() {
        return status;
    }

    public String getTenantId() {
        return tenantId;
    }

    public String getPropertyID() {
        return propertyID;
    }
    
    
}

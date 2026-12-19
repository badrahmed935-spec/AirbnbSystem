/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airbnbsystem.Property;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 *
 * @author Ali Gaber
 */
public class Review {
    private String id;
    private String tenantId;
    private String propertyId;
    private String leaseId;
    private int rating;
    private String comment;
    private LocalDateTime createdAt;
    private boolean published;
    
    
    public Review(String tenantId,
            String propertyId,
            String leaseId,
            int rating, 
            String comment){
        
        this.id = "Review" + UUID.randomUUID();
        this.createdAt = LocalDateTime.now();
        
        this.rating = rating;
        this.tenantId = tenantId;
        this.propertyId = propertyId;
        this.leaseId = leaseId;
        this.comment = comment;
        this.published = false;
    }
    
    public boolean isRatingValid(){
        if(this.rating <1 || this.rating>5){
            throw new IllegalArgumentException("Invalid rating, Must be betwenn 1 and 5");
        }
        return true;
    }
    public void Publish(){
        this.published = true;
    }
    
    public boolean canReview(Lease lease, String tenantId, String propertyId){
        return lease.getStatus() == LeaseStatus.ENDED || lease.getStatus() == LeaseStatus.TERMINATED
                || String.valueOf(lease.getTenantId()).equals(tenantId)
                || lease.getPropertyID().equals(propertyId);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getId() {
        return id;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public String getLeaseId() {
        return leaseId;
    }

    public String getTenantId() {
        return tenantId;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }

    public boolean isPublished() {
        return published;
    }
    
    
}

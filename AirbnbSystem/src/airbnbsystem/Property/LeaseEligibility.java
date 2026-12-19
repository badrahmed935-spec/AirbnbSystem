/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airbnbsystem.Property;

/**
 *
 * @author Ali Gaber
 */
public interface LeaseEligibility {
    boolean hasEndedLease(String tenantId, String propertyId);
}

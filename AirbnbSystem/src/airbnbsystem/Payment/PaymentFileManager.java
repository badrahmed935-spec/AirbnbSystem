/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airbnbsystem.Payment;

import airbnbsystem.Property.Lease;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Ali Gaber
 */
public class PaymentFileManager {
    private static final String FILE_NAME = "Payments.csv";
    
    public void savePayments(Map<String, Payment> payments){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))){
            
            for(Payment payment: payments.values()){
                writer.write(
                        payment.getId() + ","+
                        payment.getLease().getId() + ","+
                        payment.getLease().getTenantId()+","+
                        payment.getLease().getPropertyID()+","+
                        payment.getKind() + ","+
                        payment.getAmount() + ","+
                        payment.getdueDate() + ","+
                        payment.getpaidDate()+","+
                        payment.getStatus()
                );
                writer.newLine();
            }
        }catch(IOException e){
            System.out.println("Error saving payment: " + e.getMessage());
        }
    }
    
    
    public Map<String, Payment> loadPayments(){
        Map<String, Payment> payments = new HashMap<>();
        
        File file = new File(FILE_NAME);
        
        if(!file.exists()){
            return payments;
        }
        
        try(BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))){
            String line;
            while((line = reader.readLine()) != null){
                
                if(line.trim().isEmpty()){
                    continue;
                }
                
                String[] data = line.split(",");
                String Id = data[0];
                String leaseId = data[1];
                String tenantId = data[2];
                String propertyId = data[3];
                PaymentKind kind = PaymentKind.valueOf(data[4]);
                BigDecimal amount = new BigDecimal(data[5]);
                LocalDate dueDate = LocalDate.parse(data[6]);
                LocalDateTime paidDate = LocalDateTime.parse(data[7]);
                PaymentStatus status = PaymentStatus.valueOf(data[8]);
                
                Lease lease = new Lease(tenantId, propertyId);
                Payment payment = new Payment(lease, dueDate, amount, kind);
                payment.setId(Id);
                payment.setPaidDate(paidDate);
                payment.setStatus(status);
                
                payments.put(Id, payment);
                System.out.println("Payments loaded successfully");
            }
        }catch(IOException e){
            System.out.println("Error loading payments: " + e);
        }
        
        return payments;
    }
}

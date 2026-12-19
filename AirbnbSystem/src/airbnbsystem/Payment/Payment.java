/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airbnbsystem.Payment;

import airbnbsystem.Property.Lease;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 *
 * @author Ali Gaber
 */
public class Payment {
    private String id;
    private Lease lease;
    private PaymentKind kind;
    private BigDecimal amount;
    private LocalDate dueDate;
    private LocalDateTime paidDate;
    private PaymentStatus status;
    
    public Payment(Lease lease, LocalDate dueDate, BigDecimal amount, PaymentKind kind){
        this.id = "Payment" + UUID.randomUUID();
        this.lease = Objects.requireNonNull(lease, "Lease field is required");
        this.dueDate = Objects.requireNonNull(dueDate, "DueDate field is required");
        this.kind = Objects.requireNonNull(kind, "Kind field is required");
        
        this.status = PaymentStatus.DUE;
        this.paidDate = null;
        
        if(amount == null || amount.signum() <=0 ){
            throw new IllegalArgumentException("amount must be grater than Zero");
        }
        
        this.amount = amount;
    }
    public boolean isOverDue(LocalDate today){
        return dueDate.isAfter(today);
    }
    public void markPaid(LocalDateTime painOn){
        paidDate = LocalDateTime.now();
        status = PaymentStatus.PAID;
    }
    public void refreshStatus(LocalDate today){
        if(status == PaymentStatus.DUE && isOverDue(today)){
            status = PaymentStatus.LATE;
        }
    }

    public Lease getLease() {
        return lease;
    }
    
    public String getId(){
        return id;
    }
    public BigDecimal getAmount(){
        return amount;
    }
    public LocalDate getdueDate(){
        return dueDate;
    }
    public LocalDateTime getpaidDate(){
        return paidDate;
    }
    public PaymentStatus getStatus(){
        return status;
    }
    public PaymentKind getKind(){
        return kind;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setPaidDate(LocalDateTime paidDate) {
        this.paidDate = paidDate;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
    
}

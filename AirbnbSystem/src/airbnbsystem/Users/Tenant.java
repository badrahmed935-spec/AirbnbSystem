/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airbnbsystem.Users;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import airbnbsystem.Property.Property;
/**
 *
 */
public class Tenant extends User {
    private List<Property> favoriteProperties = new ArrayList<>();
    private List<Property> bookedHistory = new ArrayList<>();
    private double walletBalance =0.0;
    private static int totalTenants=0;
    private double rating =0.0;
    private int ratingCount=0;

    public Tenant() {
        totalTenants+=1;
    }

    public Tenant(int ID, String name, String email, String password, String phone,double walletBalance) {
        super(ID, name, email, password, phone);
        totalTenants+=1;
        this.walletBalance=walletBalance;
        saveToCSV();
    }

    public List<Property> getFavoriteProperties() {
        return favoriteProperties;
    }

    public void setFavoriteProperties(List<Property> favoriteProperties) {
        this.favoriteProperties = favoriteProperties;
    }

    public List<Property> getBookedHistory() {
        return bookedHistory;
    }

    public void setBookedHistory(List<Property> bookedHistory) {
        this.bookedHistory = bookedHistory;
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    public void setWalletBalance(double walletBalance) {
        this.walletBalance = walletBalance;
    }

    public static int getTotalTenants() {
        return totalTenants;
    }

    public static void setTotalTenants(int totalTenants) {
        Tenant.totalTenants = totalTenants;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getRatingCount() {
        return ratingCount;
    }

    public void setRatingCount(int ratingCount) {
        this.ratingCount = ratingCount;
    }
    
        @Override
     public String getRole() {
    return "TENANT";
  }
     
    @Override
    public void saveToCSV() {
    try (PrintWriter out = new PrintWriter(new FileWriter("Users.csv", true))) {
        out.println(super.getID() + "," + getRole() + "," + super.getName() + "," + super.getEmail() + "," + super.getPassword() + "," + super.getPhone());
    } catch (IOException e) {
        System.out.println("Error saving Tenant to CSV: " + e.getMessage());
    }
 }
    
    public void addToFavorites(Property p){
        if(p==null){
            System.out.println("cannot add this property");
        }else{
             for (Property existing : favoriteProperties) {
        if (existing.getId() == p.getId()) {
            System.out.println("Property already exists in Favorite's list");
            return;
            }
         }
             favoriteProperties.add(p);
      }
    }
    public boolean removeFromFavorites(int propertyId){
        for (int i = 0; i < favoriteProperties.size(); i++) {
        if (favoriteProperties.get(i).getId() == propertyId) {
            favoriteProperties.remove(i);
            return true;
        }
    }
       System.out.println("Property with ID " + propertyId + " not found");
       return false;
    }
    public void addBalance(double amount){
        if(amount>0){
            walletBalance+=amount;
        }else{
            System.out.println("cannot add amount by nagative");
        }
    }
    public boolean canAffort(double totalCost){
        if(walletBalance>=totalCost){
            return true;
        }else{
            return false;
        }
    }
    public void recordBooking(Property p) {
    if (p == null) {
        System.out.println("Cannot record booking for a null property");
        return;
    }
      bookedHistory.add(p);
    }
        
    public int getBookingsCount(){
        return bookedHistory.size();
    }
    public int getFavoritesCount(){
        return favoriteProperties.size();
    }
    
    public void updateRating(double newRating){
        if(newRating>0.0 && newRating<=5.0){
            rating = ((rating * ratingCount) + newRating) / (ratingCount + 1);
            ratingCount++;
        }else{
            System.out.println("cannot put this rating");
        }
    }
    public void deductBalance(double amount){
        if(walletBalance>=amount && amount>0){
            walletBalance-=amount;
        }else{
            System.out.println("cannot deduct this amount of money");
        }
    }

    public void displayDetails() {
    System.out.println("=== Tenant Details ===");
    System.out.println("ID: " + getID());
    System.out.println("Name: " + getName());
    System.out.println("Email: " + getEmail());
    System.out.println("Phone: " + getPhone());
    System.out.println("Wallet Balance: " + walletBalance);
    System.out.println("Rating: " + rating + " (" + ratingCount + " reviews)");
    System.out.println("Favorites Count: " + favoriteProperties.size());
    System.out.println("Booked History Count: " + bookedHistory.size());
  }
    
}

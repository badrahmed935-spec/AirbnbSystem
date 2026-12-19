/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package airbnbsystem.Users;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * 
 */
public class User {
   private int ID;
   private String name;
   private String email;
   private String password;
   private String phone;
   static int totalUsers;
   public User(){
       totalUsers+=1;
   }
   
public User(int ID, String name, String email, String password, String phone){
    this.ID=ID;
      this.name=name;
      this.email=email;
      this.password=password;
      this.phone=phone;
      this.totalUsers+=1;
   }
    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public static int getTotalUsers() {
        return totalUsers;
    }

    public static void setTotalUsers(int totalUsers) {
        User.totalUsers = totalUsers;
    }
    
    public boolean login(String inputEmail, String inputPassword) {
        if (inputEmail == null || inputPassword == null) {
            System.out.println("Email and password cannot be empty");
            return false;
        }

    boolean emailMatch = inputEmail.equals(this.email);
    boolean passMatch = inputPassword.equals(this.password);

    if (emailMatch && passMatch) {
        System.out.println("Your login is successful");
        return true;
    } else if (!emailMatch && !passMatch) {
        System.out.println("Both your email and password are wrong, check them");
        return false;
    } else if (!emailMatch) {
        System.out.println("Your email is wrong, check it");
        return false;
    } else {
        System.out.println("Your password is wrong, check it");
        return false;
    }
  }
    public void updateProfile(String newName,String newPhone){
       if(newName!=null&&newPhone!=null){
        this.name=newName;
        this.phone=newPhone;
       }else{
           System.out.println("Enter a newName and a newPhone");
       }
    }
    public String getRole() {
    return "USER";
  }
    public void saveToCSV() {
    try (PrintWriter out = new PrintWriter(new FileWriter("Users.csv", true))) {
        out.println(ID + "," + getRole() + "," + name + "," + email + "," + password + "," + phone);
    } catch (IOException e) {
        System.out.println("Error saving user to CSV: " + e.getMessage());
    }
 }

    public void displayDetails() {
    System.out.println("=== User Details ===");
    System.out.println("ID: " + ID);
    System.out.println("Role: " + getRole());
    System.out.println("Name: " + name);
    System.out.println("Email: " + email);
    System.out.println("Phone: " + phone);
  }
}

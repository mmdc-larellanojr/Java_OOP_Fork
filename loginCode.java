/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MotorPHAppInterface;

/**
 *
 * @author athaliah
 */

import com.opencsv.CSVReader;
import java.io.FileReader;

public class loginCode {
    public static boolean isUserExist (String usernameInput, String passwordInput) {
        String filepath = " employeedata.csv";
        boolean found = false ;
        
        try (CSVReader reader  = new CSVReader (new FileReader(filepath))) {
            String [] line ;
            reader.readNext();
            
            while ((line = reader.readNext()) != null) { 
                String username = line[0].trim();
                String password = line[1].trim();
                
                if (username.equals(usernameInput) && password.equals(passwordInput)) {
                    found = true;
                    break;
            }
        }
            
        }catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
        return found;
    }
}

        
    
  

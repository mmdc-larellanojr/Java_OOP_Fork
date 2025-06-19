/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MotorPHEmployeeAppInterface;

import com.opencsv.CSVReader;
import java.io.FileReader;


/**
 *
 * @author athaliah
 */
public class Homework3Action {
    public static boolean isCoverageExist (String employeeNumberInput,String DateInput, String StartDateInput, String EndDateInput) {
        String filepath = "AttendanceRecord.csv";
        boolean found = false ;
        
        try (CSVReader reader  = new CSVReader (new FileReader(filepath))) {
            String [] line ;
            reader.readNext();
            
            while ((line = reader.readNext()) != null) { 
                String employeeNumber = line[0].trim();
                String date = line[3].trim();
                String startDate  = line[4].trim();
                String endDate = line[5].trim();
                
                if (employeeNumber.equals(employeeNumberInput) && date.equals(DateInput) && startDate.equals(StartDateInput) && endDate.equals(EndDateInput) ) {
                    found = true;
                    break;
            }
        }
            
        }catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
        return found;
    }

    static boolean isCoverageExist(String text, String text0, String text1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

    


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MotorPHEmployeeAppInterface;

import com.opencsv.CSVWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author athaliah
 */
public class AttendanceRecord {
    
   
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("H:mm");
        
        private String employeeNumber;
        private String lastName;
        private String firstName;
        private LocalDate date;
        private LocalTime logIn;
        private LocalTime logOut;
        
        public static void main (String[] args) throws IOException {
        
       String filepath = "AttendanceRecord.csv";
       try (CSVWriter writer = new CSVWriter (new FileWriter(filepath))) {
           String[] header = {"Employee #" , "Last Name","First Name","Date","Log In","Log Out"};
           
           
        String[] row1 = { "10001","Garcia","Manuel III","06/03/2024","8:59","18:31"};
        String[] row2 = {"10002","Lim","Antonio","06/03/2024","10:35","19:44"};
        String[] row3 = {"10003","Reyes","Sofia","06/03/2024","9:15","17:50"};
        String[] row4 = {"10004","Cruz","Michael","06/03/2024","7:45","16:30"};
        String[] row5 = {"10005","Santos","Isabel","06/03/2024","9:00","18:00"};
        String[] row6 = {"10006","Lopez","Daniel","06/03/2024","8:30","17:15"};
        String[] row7 = {"10007","Gonzales","Andrea","06/03/2024","10:00","19:00"};
        String[] row8 = {"10008","Ramirez","Joshua","06/03/2024","8:40","17:25"};
        String[] row9 = {"10009","Torres","Samantha","06/03/2024","9:20","18:05"};
        String[] row10 = {"10010","Perez","Christopher","06/03/2024","7:55","16:40"};
        
           writer.writeNext(header);
           writer.writeNext(row1);
           writer.writeNext(row2);
           writer.writeNext(row3);
           writer.writeNext(row4);
           writer.writeNext(row5);
           writer.writeNext(row6);
           writer.writeNext(row7);
           writer.writeNext(row8);
           writer.writeNext(row9);
           writer.writeNext(row10);

              } catch (Exception e) { 
           System.out.println("Exception Occured: " + e.getMessage());
       }
    }

}


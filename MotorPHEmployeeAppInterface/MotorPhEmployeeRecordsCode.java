/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MotorPHEmployeeAppInterface;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author athaliah
 */
public class MotorPhEmployeeRecordsCode {
    private static final String CSV_FILE = "EmployeeData.csv";
    
    public static void loadCSVToTableCode (JTable table) throws CsvException {
        try(CSVReader reader = new CSVReader (new FileReader(CSV_FILE))) {
            List<String[]> allRows = reader.readAll();
            if(!allRows.isEmpty()) {
                String[] headers = allRows.get(0);
                DefaultTableModel model = new DefaultTableModel (headers,0);
                
                for(int i=1; i<allRows.size(); i++) {
                    model.addRow(allRows.get(i));
                   
                }
                table.setModel(model);
            }
        } catch (IOException | CsvException e) {
            
        }
   }
        public static boolean insertEmployee (String employeeNumber,
                String lastName, String firstName, String sssNumber, 
                String philHealthNumber, String tin, String pagIbigNumber) throws FileNotFoundException, IOException {
            int newEmployeeNumber = 1;
            try(CSVReader reader = new CSVReader (new FileReader(CSV_FILE))) {
                List<String[]> rows = reader.readAll();
                for (int i = 1; i < rows.size(); i++) {
                    int currentEmployeeNumber = Integer.parseInt(rows.get(i)[0]);
                    if (currentEmployeeNumber >= newEmployeeNumber) {
                        newEmployeeNumber = currentEmployeeNumber +1;
            }
                    
        }
            } catch(Exception e) {
                System.out.println("Error Occured");
                return false;
        }
            
        try(CSVWriter writer = new CSVWriter (new FileWriter (CSV_FILE, true))) { 
            File file = new File(CSV_FILE);
            if(!file.exists() || file.length() == 0) {
               writer.writeNext(new String[] {
                    String.valueOf
                    (newEmployeeNumber),lastName,firstName,sssNumber,
                        philHealthNumber,tin,pagIbigNumber});
                return true;   
        }
            
        } catch(IOException e) { 
            return false;
    }
        return true;
    }
}




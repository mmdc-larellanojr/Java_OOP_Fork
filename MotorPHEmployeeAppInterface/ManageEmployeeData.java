/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MotorPHEmployeeAppInterface;

import com.opencsv.exceptions.CsvException;
import javax.swing.JTable;

/**
 *
 * @author athaliah
 */
public class ManageEmployeeData extends javax.swing.JFrame {
    
    public ManageEmployeeData () throws CsvException {
        initComponents();
        JTable EmployeeDataTbl = null;
        MotorPhEmployeeRecordsCode.loadCSVToTableCode(EmployeeDataTbl);
    }

    private void initComponents() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}

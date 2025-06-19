/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MotorPHEmployeeAppInterface;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author athaliah
 */
public class ClassDiagramForDepatment {
    
    //-departmentId:int
    private int departmentId;
    //-departmentName: String
    private String departmentName;
    
    // List to hold the employees
    private List<EmployeeData> employees;
    
    //Constructor
    public ClassDiagramForDepatment (int departmentId, String departmentName) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.employees = new ArrayList<>();
}
    //+getDepartmentId():: int
    public int getDepartmentId() {
    return departmentId;
}
    //+getDepartmentName()::String
    public String getDepartmentName() {
    return departmentName;
}
    //+addEmployee(employee:Employee)::void
    public void addEmployee(EmployeeData employee) {
        employees.add(employee);
        System.out.println("Employee added: " + employee.getFirstName() + " " + employee.getLastName());
}
    //+removeEmployee(employeeId:int)::void
    public void removeEmployee (int employeeId) {
     EmployeeData toRemove = null;
     for(EmployeeData emp : employees) {
         if (emp.getEmployeeId() == employeeId) {
             toRemove = emp;
             break;
         }
     }
     if (toRemove != null) {
         employees.remove(toRemove);
         System.out.println("Employee ID "+ employeeId + " is removed!");
} else {
         System.out.println("Employee ID Number:" + employeeId + "not Found!");
     }
     
}
    //+listAllEmployeesInDepartment()::List
    public List<EmployeeData> listAllEmployeeInDepartment () {
        return new ArrayList<>(employees);
    }
}
    


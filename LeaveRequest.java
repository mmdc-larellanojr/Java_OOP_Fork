/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cp1.employee;

import java.time.LocalDate;
/**
 *
 * @author athaliah
 */
public class LeaveRequest {
    
    //-requestId:int
    private int requestId;
    //-employeeId:int
    private int employeeId;
    //-startDate : Date
    private LocalDate startDate;
    //endDate : Date
    private LocalDate endDate;
    //-reason:String
    private String reason;
    //-status:String
    private String status;
    
    //Constructor
    public LeaveRequest ( int requestId, int employeeId, LocalDate startDate, 
            LocalDate endDate,String reason, String status ) {
        
        this.requestId =requestId;
        this.employeeId = employeeId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = status;
}
    //+getRequestId()::int
    public int getRequestId () {
        return requestId;
}
    //+getemployeeIds()::int
    public int getEmployeeId () {
        return employeeId;
}
    //+getStartDate()::LocalDate
    public LocalDate getStartDate () {
        return startDate;
}        
    //+setStartDate(startDate:LocalDate)::void
    public void setStartDate (LocalDate startDate) {
      this.startDate = startDate;
        System.out.println(" Start Date: ");
}
    //+getEndDate()::LocalDate
    public LocalDate getEndDate () {
        return endDate;
}        
    //+setEndDate(endDate:LocalDate)::void
    public void setEndDate (LocalDate endDate) {
      this.endDate = endDate;
        System.out.println("End Date: ");
}
    //+getReason()::String
    public String getReason () {
        return reason;
}        
    //+setReason(reason:String)::void
    public void setReason (String reason) {
      this.reason = reason;
        System.out.println("Reason: ");
}
    //+getStatus()::String
    public String getStatus () {
        return status;
}        
    //+setStatus(status:String)::void
    public void setStatus (String status) {
      this.status = status;
        System.out.println("Status: ");
}
    //For Displaying Purposes
    public void displayLeaveRequest() {
        System.out.println("----- LEAVE REQUEST DETAILS -----");
        System.out.println("Request ID: " + requestId);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Start Date: " + startDate);
        System.out.println("End Date: " + endDate);
        System.out.println("Reason: " + reason);
        System.out.println("Status: " + status);
        System.out.println("---------------------------------");  
    }
        
}

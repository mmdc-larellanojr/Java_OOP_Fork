/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MotorPHEmployeeAppInterface;

/**
 *
 * @author athaliah
 */
public class ClassDiagramForPosition {
    //-positionId:int
    private final String positionId;
    //positionName:String
    private String positionName;
    //-desscription:String
    private String description;
    
    //Constructor
    public ClassDiagramForPosition ( String positionId, String positioName, String description ) {
        this.positionId = positionId;
        this.positionName = positionName;
        this.description = description;
    }
    
    //+getPositionId()::int
    public String getPositionId () {
        return positionId;
}
    //+getPositionName()::String
    public String getPositionName() {
        return positionName;
}
    //+getDescription()::String
    public String getDescription() {
        return description;
    }
    //+setDescription(desription:String)::void
    public void seDescription (String description) { 
       this.description = description;
        System.out.println("Job Description: " + description);
    }
}
    

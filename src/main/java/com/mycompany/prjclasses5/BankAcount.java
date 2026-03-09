/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prjclasses5;

/**
 *
 * @author lab_services_student
 */
public class BankAcount {
    private String strAcountHolderName, strAcountType;
    private double dblCurrentBalance;
    
    public void setName(String strName)
    {
        strAcountHolderName= strName;
        
    }
    public String getName()
    {
       return  strAcountHolderName;
       
    }
    public void setType(String strType)
    {
     strAcountType= strType;
     
    }
    public String getTpe()
    {
        return strAcountType;
        
    }
    
    public void setCurrentBalance(double dblBalance)
    {
        dblCurrentBalance= dblBalance;
        
    }
    public double getCurrentBlance()
    {
        return (dblCurrentBalance + ( dblCurrentBalance* 0.5));
    }
            
    
}

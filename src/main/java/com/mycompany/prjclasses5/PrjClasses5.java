/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prjclasses5;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class PrjClasses5 {

    private static BankAcount b = new BankAcount  ();
    
    
    
    public static void main(String[] args) {
        String strName =JOptionPane.showInputDialog(null, "please enter the Account Holder Name:");
        String strType = JOptionPane.showInputDialog(null, " please enter Account Type:");
        double dblBalance = Double.parseDouble(JOptionPane.showInputDialog(null, " please enter you current  balance:"));
        
        
        b.getName();
        b.getTpe();
        b.getCurrentBlance();
        
        
        printAccount();
    }
    public static void printAccount()
    {
        String strOutput= "ACCOUNT REPORT:\n\n"+ 
                           "NAME: "+ b.getTpe()+ "\n"+
                           "BALANCE WITH INTEREST:" + b.getCurrentBlance();
        
        JOptionPane.showMessageDialog(null, strOutput);
        
        
        
        
                
        
        
       
    }
}

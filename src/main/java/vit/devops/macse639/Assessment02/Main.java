/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vit.devops.macse639.Assessment02;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



/**
 *
 * @author hp
 */

public class Main {
    private static final Logger logger =LogManager.getLogger(   Main.class);
    public static void main(String args[])
    {
        
        Project p=new Project();
        Employee e=new Employee();
        Report r=new Report();
        p.addproject();
        e.addEmployee();
        r.generateReport();
         logger.info("Logger dependency successfully added");
        
        
    }
}

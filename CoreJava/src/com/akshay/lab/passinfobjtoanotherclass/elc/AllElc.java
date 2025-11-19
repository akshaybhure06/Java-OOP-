package com.akshay.lab.passinfobjtoanotherclass.elc;

import com.akshay.lab.passinfobjtoanotherclass.blc.Manager;
import com.akshay.lab.passinfobjtoanotherclass.blc.Managers; 
import com.akshay.lab.passinfobjtoanotherclass.blc.Trainer; 
import com.akshay.lab.passinfobjtoanotherclass.blc.Sourcing; 
import com.akshay.lab.passinfobjtoanotherclass.blc.TaxUtil;

public class AllElc {
    public static void main(String[] args) {
        Manager emp = new Manager(101, "Akshay", 30000, 5000, 4000);
        Managers mgr = new Managers(201, "Ravi", 40000, 6000, 5000, 3000);
        Trainer tr = new Trainer(301, "Neha", 35000, 4000, 3000, 4, 1000);
        Sourcing sr = new Sourcing(401, "Pooja", 25000, 2000, 1000, 100, 90, 10);

        System.out.println("Employee Gross Salary: " + emp.calculateGrossSalary());
        System.out.println("Employee Tax: " + TaxUtil.calculateTax(emp));

        System.out.println("Manager Gross Salary: " + mgr.calculateGrossSalary());
        System.out.println("Manager Tax: " + TaxUtil.calculateTax(mgr));

        System.out.println("Trainer Gross Salary: " + tr.calculateGrossSalary());
        System.out.println("Trainer Tax: " + TaxUtil.calculateTax(tr));

        System.out.println("Sourcing Gross Salary: " + sr.calculateGrossSalary());
        System.out.println("Sourcing Tax: " + TaxUtil.calculateTax(sr));
    }
}


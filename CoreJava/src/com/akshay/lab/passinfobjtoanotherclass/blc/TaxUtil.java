package com.akshay.lab.passinfobjtoanotherclass.blc;


public class TaxUtil {

    public static double calculateTax(Manager e) {
        double gross = e.calculateGrossSalary();
        return (gross > 50000) ? gross * 0.20 : gross * 0.05;
    }

    public static double calculateTax(Managers m) {
        double gross = m.calculateGrossSalary();
        return (gross > 50000) ? gross * 0.20 : gross * 0.05;
    }

    public static double calculateTax(Trainer t) {
        double gross = t.calculateGrossSalary();
        return (gross > 50000) ? gross * 0.20 : gross * 0.05;
    }

    public static double calculateTax(Sourcing s) {
        double gross = s.calculateGrossSalary();
        return (gross > 50000) ? gross * 0.20 : gross * 0.05;
    }
}

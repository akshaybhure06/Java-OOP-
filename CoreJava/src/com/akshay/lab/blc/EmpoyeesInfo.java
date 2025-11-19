package com.akshay.lab.blc;

public class EmpoyeesInfo {
    int employeeId;
    String employeeName;
    double employeeSalary;
    char employeeGrade;

    // Method to set employee details
    public void getEmployeeInfo(int id, String name, double salary) {
        employeeId = id;
        employeeName = name;
        employeeSalary = salary;
    }

    // Method to assign grade based on salary
    public void gradeAsPerSalary() {
        if (employeeSalary >= 100000) {
            employeeGrade = 'A';
        } else if (employeeSalary >= 75000) {
            employeeGrade = 'B';
        } else if (employeeSalary >= 50000) {
            employeeGrade = 'C';
        } else {
            employeeGrade = 'D';
        }
    }

    // Method to display employee details
    public void setEmployeeInfo() {
        System.out.println("Employee ID     : " + employeeId);
        System.out.println("Employee Name   : " + employeeName);
        System.out.println("Employee Salary : " + employeeSalary);
        System.out.println("Employee Grade  : " + employeeGrade);
    }
}

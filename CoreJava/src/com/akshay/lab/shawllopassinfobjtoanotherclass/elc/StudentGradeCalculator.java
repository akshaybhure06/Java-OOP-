package com.akshay.lab.shawllopassinfobjtoanotherclass.elc;

import java.util.Scanner;

import com.akshay.lab.shawllopassinfobjtoanotherclass.blc.CalculateStudentGrade;
import com.akshay.lab.shawllopassinfobjtoanotherclass.blc.Student;
import com.akshay.lab.shawllopassinfobjtoanotherclass.blc.StudentGrade;


public class StudentGradeCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter student marks: ");
        int marks = sc.nextInt();
        Student student = new Student(name, marks);
        StudentGrade studentGrade = CalculateStudentGrade.calculateGrade(student);
        System.out.println(studentGrade);

        sc.close();
    }
}


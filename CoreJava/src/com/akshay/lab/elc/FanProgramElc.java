package com.akshay.lab.elc;

import java.util.Scanner;
import com.akshay.lab.blc.FanProgram;

public class FanProgramElc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FanProgram fan = new FanProgram();

        System.out.print("Enter Fan Name: ");
        fan.FanName = scanner.nextLine();

        System.out.print("Enter Coil Type (e.g., Copper/Aluminium): ");
        fan.CoilName = scanner.nextLine();

        System.out.print("Enter Number of Wings: ");
        fan.FanWings = scanner.nextInt();

        fan.SwitchOn();
        fan.SwitchOFF();

        scanner.close();
    }


	}



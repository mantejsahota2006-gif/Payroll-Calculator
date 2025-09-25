package com.pluralsight;

import java.util.Scanner;

public class payrollCalculator {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = scn.nextLine();

        System.out.println("Enter hours worked: ");
        double hoursWorked = scn.nextDouble();

        System.out.println("Enter pay rate: ");
        double payRate = scn.nextDouble();

        double grossPay = hoursWorked * payRate;

        System.out.println("Employee: " + name);
        System.out.println("Gross Pay: $" + grossPay);
    }
}

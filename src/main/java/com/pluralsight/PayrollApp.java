package com.pluralsight;


import java.util.Scanner;

public class PayrollApp {
    public static void main(String[] args) {
        // initialize  a scanner
        Scanner payScanner = new Scanner(System.in);

        // ask the employee for their name
        System.out.print("Write your name here: ");

        // create a variable to store the name
        String name = payScanner.nextLine();

        //  ask for the number of hours the employee worked
        System.out.print("Write the number of hours you worked here : ");

        // create a variable to save the number of hours worked
        int hoursWorked = payScanner.nextInt();
        // ask for the pay rate
        System.out.print("Write your pay rate here: " );

        // create a variable to store the pay rate
        double payRate = payScanner.nextDouble();
        // Calculate the gross pay by multiplying the hours worked and pay rate
        double grossPay = hoursWorked * payRate;
// print the results
        System.out.println("Hello " + name + " your Gross pay is " + grossPay);




    }
}

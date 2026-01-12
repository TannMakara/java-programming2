package org.example.condition;

import java.util.Scanner;

public class IfConditions {
    public static void main(String[] args) {

        double average = 0;
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an average: ");
        average = input.nextDouble();

        // If Statement
        if(average < 25) {
            System.out.println("Average is less than 25");
            System.out.println("You are failed");
            System.out.println("Please try again next month");
        }

        if (average >= 25) {
            System.out.println("Average is greater than 25");
            System.out.println("You are pass");
            System.out.println("Congratulations!");
        }
    }
}

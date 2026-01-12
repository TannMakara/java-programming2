package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please input id : ");
        String stuedentID = sc.next();

        System.out.print("Please input name : ");
        String stuedentName = sc.next();

        System.out.print("Please input gender : ");
        String studentGender = sc.next();

        System.out.print("Please input date of birth : ");
        String dateOfbirth = sc.next();

        System.out.println("Please input place of birth:");
        String placeOfBirth = sc.next();

//        System.out.print("Please input average : ");
//        double average = sc.next();

        System.out.println("Student:ID = " + stuedentID);
        System.out.println("Student:name = " + stuedentName);
        System.out.println("Student:gender = " + studentGender);
        System.out.println("Student:date of birth = " + dateOfbirth);
        System.out.println("Student:place of birth =" + placeOfBirth);

    }
}
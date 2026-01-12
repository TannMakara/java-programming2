package org.example.HomeWork;

import java.util.Scanner;

public class Basic_Output {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please input name: ");
        String studentName = sc.next();

        System.out.print("Please input old: ");
        String studentOld = sc.next();

        System.out.print("Please input address: ");
        String studentAddrress = sc.next();

        System.out.print("Student:name = " + studentName);
        System.out.print("Student:old = " + studentOld);
        System.out.print("Student:Address = " + studentAddrress);
    }
}

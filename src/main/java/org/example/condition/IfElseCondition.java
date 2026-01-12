package org.example.condition;

public class IfElseCondition {
    public static void main(String[] args) {

        //Average = Pass
        //Absent > 10
        //=> Failed

//        int absent = 12;
//        double average = 30.50;
//
//        if(average >= 25 && absent <= 10) {
//            System.out.println("Pass");
//            System.out.println("Congratulation!!!");
//        }
//        else {
//            System.out.println("Fail");
//            System.out.println("Try again next year.");
//        }
//
//        if(average <25 || absent > 10){
//            System.out.println("Fail");
//        }

        int number = 2023;

        if(number %2 == 0) {
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }
    }
}

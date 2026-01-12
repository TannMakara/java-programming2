package org.example;

public class Operator {
    public static void main(String[] args) {
        //Operator
        //1. Arithmetic Operator

        int a = 20;
        int b = 30;

        int total = a + b;
        int subtotal = a - b;
        int mult = a * b;
        int div = b / a;
        int remainder = b % a;

        System.out.println("Total = " + total);
        System.out.println("Subtotal = " + subtotal);
        System.out.println("Mult = " + mult);
        System.out.println("Div = " + div);
        System.out.println("Remainder = " + remainder);

        //2. Comparison Operators
        System.out.println(a == b);
        System.out.println(a != b);
        System.out.println(a > b);
        System.out.println(a < b);

        //3. Logical Operators
        System.out.println("Logical Operators");
        boolean x = true;
        boolean y = false;
        System.out.println(x && y);
        System.out.println(x || y);
        System.out.println(!x);
        System.out.println(!x || !y);
        System.out.println(!x && !y);
    }
}

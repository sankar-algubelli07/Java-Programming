
package com.operators;

public class OperatorsDemo1 {

    // Static variables: These variables belong to the class.
    static int a = 10;
    static int b = 20;
    static int c = 60;
    static int d = 30;

    

    public static void main(String[] args) {

        // 1. STRING CONCATENATION
        // The + operator joins strings and numbers.
        // First, the string is joined with a.
        // Then b is also joined as a string.
        // Output: addition of two numbers :1020

        System.out.println("addition of two numbers :" + a + b);


        // 2. ARITHMETIC ADDITION
        // Parentheses have higher priority than string concatenation.
        // First, a + b is calculated.
        // Then the result is joined with the string.
        // Output: addition of two numbers :30

        System.out.println("addition of two numbers :" + (a + b));


        // 3. SUBTRACTION
        // Without parentheses, String + int is evaluated first.
        // Therefore, ("text" + c) - d is invalid.
        // Parentheses solve this problem by calculating c - d first.
        // Output: subtraction of two numbers :30

        System.out.println("subtraction of two numbers :" + (c - d));


        // 4. MULTIPLICATION
        // * operator multiplies two numbers.
        // 10 * 20 = 200
        // Output: multiplication of two numbers :200

        System.out.println("multiplication of two numbers :" + a * b);


        // 5. DIVISION
        // / operator gives the quotient.
        // 20 / 10 = 2
        // Output: division of two numbers :2

        System.out.println("division of two numbers :" + b / a);


        // 6. MODULUS
        // % operator gives the remainder.
        // 20 % 10 = 0
        // Output: modulus of two numbers :0

        System.out.println("modulus of two numbers :" + b % a);

    }
}

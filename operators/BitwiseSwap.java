
package com.operators;

import java.util.Scanner;

public class BitwiseSwap {

    public static void main(String[] args) {

        // Creating Scanner object to get input from user
        Scanner sc = new Scanner(System.in);

        // Reading first number from user
        System.out.println("Enter a value:");
        int a = sc.nextInt();

        // Reading second number from user
        System.out.println("Enter b value:");
        int b = sc.nextInt();

        // Displaying values before swapping
        System.out.println("Before Swapping values");
        System.out.println("a value is: " + a);
        System.out.println("b value is: " + b);

        // First step: Performing XOR operation between a and b
        // The result is stored in a
        a = a ^ b;

        // Second step: Performing XOR operation between updated a and b
        // This gives the original value of a and stores it in b
        b = a ^ b;

        // Third step: Performing XOR operation between updated a and b
        // This gives the original value of b and stores it in a
        a = a ^ b;

        // Displaying values after swapping
        System.out.println("After Swapping values");
        System.out.println("a value is: " + a);
        System.out.println("b value is: " + b);

        // Closing Scanner object
        sc.close();
    }
}

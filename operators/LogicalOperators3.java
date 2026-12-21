
package com.operators;

// Declare a class named LogicalOperators3
public class LogicalOperators3 {

    public static void main(String[] args) {

        // Initialize three integer variables
        int a = 25;
        int b = 15;
        int c = 10;

        // Logical AND (&&): Returns true only when both conditions are true
        // System.out.println((a > b) && (b > c));

        // Logical OR (||): Returns true if at least one condition is true
        // System.out.println((a > b) || (b > c));

        // Logical NOT (!): Reverses the boolean result
        // System.out.println(!(a > b));

        // Check whether a is greater than b AND b is greater than c
        boolean result = (a > b) && (b > c);

        // Print the final boolean result
        System.out.println("Boolean Result is: " + result);
    }
}

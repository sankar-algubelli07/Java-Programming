
package com.operators;

public class LogicalOperators2 {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;
        int c = 30;

        // Display the heading
        System.out.println("******Logical Operators******");

        // Logical AND (&&): Both conditions must be true
        System.out.println(true && true);   // true
        System.out.println(true && false);  // false
        System.out.println(false && true);  // false
        System.out.println(false && false); // false

        // Directly printing boolean values
        System.out.println(true);  // true
        System.out.println(false); // false
        System.out.println(false); // false
        System.out.println(false); // false

        // Pre-increment: First increase a, then compare
        // First condition is false, so the second condition is skipped
        System.out.println(++a > a && ++a < ++a); // false

        // Post-increment: First use a, then increase it
        // First condition is false, so the second condition is skipped
        System.out.println(a++ > a && ++a < ++a); // false

        // Display the final values of variables
        System.out.println("a value : " + a); // 12
        System.out.println("b value : " + b); // 20
        System.out.println("c value : " + c); // 30

        System.out.println("--------------------------");

        // Logical AND with relational operators
        System.out.println(a < b && b < c); // true: Both conditions are true
        System.out.println(a < b && b > c); // false: Second condition is false
        System.out.println(a > b && b < c); // false: First condition is false
        System.out.println(a > b && b > c); // false: Both conditions are false

        System.out.println("--------------------------");

        // Logical OR (||): At least one condition must be true
        System.out.println(true || true);   // true
        System.out.println(true || false);  // true
        System.out.println(false || true);  // true
        System.out.println(false || false); // false

        System.out.println("--------------------------");

        // Logical OR with relational operators
        System.out.println(a < b || b < c); // true: Both conditions are true
        System.out.println(a < b || b > c); // true: First condition is true
        System.out.println(a > b || b < c); // true: Second condition is true
        System.out.println(a > b || b > c); // false: Both conditions are false

        // Logical NOT (!): Reverses the boolean value
        System.out.println(!true); // false

        // Bitwise complement (~): Reverses all bits of an integer
        System.out.println(~8);  // -9
        System.out.println(40);  // 40: Prints the number directly
        System.out.println(~90); // -91
        System.out.println(~56); // -57
        System.out.println(~85); // -86

    }
}

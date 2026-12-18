
package com.operators;

public class UnaryOperators1 {

    public static void main(String[] args) {

        // Initializing three integer variables
        int a = 10;
        int b = 5;
        int c = 3;

        // Performing arithmetic operations using unary operators
        int d = a++ + ++b * c-- - --a + b++ * ++c - a-- + --b * c++;

        // Printing the final value of d
        System.out.println("d value is :" + d);

        // Performing another expression using unary operators
        int e = a++ + ++b * c-- - --a + b++ * ++c + ++a + ++b + ++c;

        // Printing the final value of e
        System.out.println("e value is :" + e);
    }
}

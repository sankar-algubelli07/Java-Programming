package com.operators;

public class UnaryOperator {

	///Unary operators are operators that work with only one operand (one variable or value).

///They are used to increase, decrease,
///  make a value positive or negative, 
/// and reverse boolean values.
    public static void main(String[] args) {

        System.out.println("----------------------------");
        System.out.println("****Unary Operators****");

        // Unary Plus (+): Represents a positive value
        int a = +10;
        System.out.println("Unary Plus: " + a);

        // Unary Minus (-): Converts positive value into negative
        int b = -10;
        System.out.println("Unary Minus: " + b);

        // Increment (++): Increases the value by 1
        int c = 10;
        c++;
        System.out.println("Increment: " + c);

        // Decrement (--): Decreases the value by 1
        int d = 10;
        d--;
        System.out.println("Decrement: " + d);

        // Logical NOT (!): Reverses true to false and false to true
        boolean e = true;
        System.out.println("Logical NOT: " + !e);

        System.out.println("--------------------------");
    }
}
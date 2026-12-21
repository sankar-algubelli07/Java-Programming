
package com.operators;

// Import Scanner class to take input from the user
import java.util.Scanner;

// Declare a class named ArirthmeticOperators1
public class ArirthmeticOperators1 {

    // Instance variable to store total marks
    int totalmarks;

    public static void main(String[] args) {

        // Create Scanner object to read input from the keyboard
        Scanner sc = new Scanner(System.in);

        // Create an object of the current class (not required here)
        // ArirthmeticOperators1 a = new ArirthmeticOperators1();

        // Read marks of first subject
        System.out.println("Enter Subject 1 Marks:");
        int sub1Marks = sc.nextInt();

        // Read marks of second subject
        System.out.println("Enter Subject 2 Marks:");
        int sub2Marks = sc.nextInt();

        // Read marks of third subject
        System.out.println("Enter Subject 3 Marks:");
        int sub3Marks = sc.nextInt();

        // Calculate total marks using addition operator (+)
        int totalMarks = sub1Marks + sub2Marks + sub3Marks;

        // Display the total marks
        System.out.println("Student Total Marks: " + totalMarks);

        // Calculate average marks using division operator (/)
        // Use parentheses to calculate total marks before dividing by 3
        double avgMarks = (double) totalMarks / 3;

        // Display the average marks
        System.out.println("Average Student Marks: " + avgMarks);

        // Close Scanner object
        sc.close();
    }
}

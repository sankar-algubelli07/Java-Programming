
package com.switchcasestatements;

import java.util.Scanner;

public class HospitalDepartment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Sankar's Hospital!");
        System.out.println("Select Department:");
        System.out.println("1. Cardiology");
        System.out.println("2. Orthopedics");

        System.out.println("Enter Department:");
        int dept = sc.nextInt();

        // Outer switch: Department selection
        switch (dept) {

        case 1 -> {

            System.out.println("Available Cardiology Doctors:");
            System.out.println("1. Dr. Ravi");
            System.out.println("2. Dr. Sankar");

            System.out.println("Select Doctor:");
            int doctor = sc.nextInt();

            // Inner switch: Cardiology doctors
            switch (doctor) {

            case 1 -> {
                System.out.println("Department: Cardiology");
                System.out.println("Doctor: Dr. Ravi");
            }

            case 2 -> {
                System.out.println("Department: Cardiology");
                System.out.println("Doctor: Dr. Sankar");
            }

            default -> {
                System.out.println("Invalid Doctor Selection.");
            }

            } // Inner switch ends

        } // Outer case 1 ends

        case 2 -> {

            System.out.println("Available Orthopedic Doctors:");
            System.out.println("1. Dr. Sam");
            System.out.println("2. Dr. Rahul");

            System.out.println("Select Doctor:");
            int orthoDoctor = sc.nextInt();

            // Inner switch: Orthopedic doctors
            switch (orthoDoctor) {

            case 1 -> {
                System.out.println("Department: Orthopedics");
                System.out.println("Doctor: Dr. Sam");
            }

            case 2 -> {
                System.out.println("Department: Orthopedics");
                System.out.println("Doctor: Dr. Rahul");
            }

            default -> {
                System.out.println("Invalid Doctor Selection.");
            }

            } // Inner switch ends

        } // Outer case 2 ends

        default -> {
            System.out.println("Invalid Department Selection.");
        }

        } // Outer switch ends

        sc.close();
    }
}

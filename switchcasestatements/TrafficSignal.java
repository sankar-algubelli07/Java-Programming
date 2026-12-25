package com.switchcasestatements;

import java.util.Scanner;

public class TrafficSignal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Traffic Signal Color:");
        System.out.println("1.REd/2.YELLOW/3.GREEN");
        String color = sc.next();

        // Convert the input into uppercase
        switch (color.toUpperCase()) {

            case "RED":
                System.out.println("STOP! Do not move.");
                break;

            case "YELLOW":
                System.out.println("WAIT! Get ready to stop.");
                break;

            case "GREEN":
                System.out.println("GO! You can move.");
                break;

            default:
                System.out.println("Invalid Traffic Signal Color.");
        }

        sc.close();
    }
}
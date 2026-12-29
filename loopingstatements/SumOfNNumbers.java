package com.loopingstatements;

import java.util.Scanner;

public class SumOfNNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n Value:");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = n; i >= 1; i--) {

            System.out.println(i);

            sum = sum + i;
        }

        System.out.println("Sum of N Numbers = " + sum);

        sc.close();
    }
}
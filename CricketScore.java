
package com.javaprojects;

import java.util.Scanner;

public class CricketScore {

    // Strike Rate Method
    double getStrikeRate(int runs, int balls) {
        double strikeRate = (double) runs / balls * 100;
        return strikeRate;
    }

    // Boundary Runs Method
    int boundaryRuns(int fours, int sixes) {
        int boundaryRuns = (fours * 4) + (sixes * 6);
        return boundaryRuns;
    }

    // Total Runs Method
    int getTotalRuns(int runs, int boundaryRuns) {
        int totalRuns = runs + boundaryRuns;
        return totalRuns;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CricketScore cs = new CricketScore();

        System.out.println("Cricket Match Score");

        System.out.println("Enter runs excluding boundary runs:");
        int r = sc.nextInt();

        System.out.println("Enter number of balls faced:");
        int b = sc.nextInt();

        if (b > 0) {
            double sr = cs.getStrikeRate(r, b);
            System.out.println("Strike Rate is: " + sr);
        } else {
            System.out.println("Balls must be greater than zero");
        }

        System.out.println("Enter fours:");
        int f = sc.nextInt();

        System.out.println("Enter sixes:");
        int s = sc.nextInt();

        int br = cs.boundaryRuns(f, s);

        System.out.println("Boundary Runs: " + br);

        int total = cs.getTotalRuns(r, br);

        System.out.println("Total Runs: " + total);

        sc.close();
    }
}

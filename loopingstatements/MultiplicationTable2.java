
package com.loopingstatements;

import java.util.Scanner;

public class MultiplicationTable2 {

    int n;

    
    void getInput() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        n = sc.nextInt();

        sc.close();
    }

    
    void printTable() {

        for (int i = 0; i <= 10; i++) {

            if (i != 0) {

                int result = n * i;

                System.out.println(n + " x " + i + " = " + result);
            }
        }
    }

    void main(String[] args) {

       
        MultiplicationTable obj = new MultiplicationTable();

        
        obj.getInput();

    }
}

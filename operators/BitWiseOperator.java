
package com.operators;

public class BitWiseOperator {

    public static void main(String[] args) {

        // BITWISE AND (&) OPERATOR
        // Returns true when both values are true.
        // For integers, the corresponding bits must both be 1.

    	System.out.println("******BitWise Operators******");
        System.out.println(true & true);   // true
        System.out.println(true & false);  // false
        System.out.println(false & true);  // false
        System.out.println(false & false); // false

        // Integer Bitwise AND:
        // 25 = 00011001
        // 97 = 01100001
        // &  = 00000001 = 1
        System.out.println(25 & 97); // 1

        System.out.println(34 & 23); // 2
        System.out.println(29 & 17); // 17
        System.out.println(56 & 72); // 8

        System.out.println("**************************");


        // BITWISE OR (|) OPERATOR
        // Returns true when at least one value is true.
        // For integers, the result bit is 1 if either bit is 1.

        System.out.println(true | true);   // true
        System.out.println(true | false);  // true
        System.out.println(false | true);  // true
        System.out.println(false | false); // false

        // Integer Bitwise OR:
        // 74 = 01001010
        // 67 = 01000011
        // |  = 01001011 = 75
        System.out.println(74 | 67); // 75

        System.out.println(38 | 83); // 119
        System.out.println(27 | 47); // 63
        System.out.println(56 | 82); // 122

        System.out.println("**************************");


        // BITWISE XOR (^) OPERATOR
        // Returns true when both values are different.
        // Returns false when both values are the same.
        // For integers, different bits produce 1.

        System.out.println(true ^ true);   // false
        System.out.println(true ^ false);  // true
        System.out.println(false ^ true);  // true
        System.out.println(false ^ false); // false

        // Integer Bitwise XOR:
        // 45 = 00101101
        // 15 = 00001111
        // ^  = 00100010 = 34
        System.out.println(45 ^ 15); // 34

        System.out.println(93 ^ 18); // 79
        System.out.println(81 ^ 70); // 23
        System.out.println(49 ^ 18); // 35

        System.out.println("**************************");


        // BITWISE COMPLEMENT (~) OPERATOR
        // It reverses every bit:
        // 0 becomes 1
        // 1 becomes 0
        //
        // Formula: ~(n) = -(n + 1)
        //
        // ~10 = -(10 + 1) = -11

        System.out.println(~10); // -11

    }
}

/*Question 16: Write a java program to find power of a number.
Input:

Base = 2
Exponent = 3

Output:

Result = 8

Explanation:

2 raised to the power 3 means 2 × 2 × 2.
The result is 8*/


import java.util.Scanner;

class PowerNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base: ");
        int base = sc.nextInt();

        System.out.print("Enter exponent: ");
        int exp = sc.nextInt();

        int result = 1;

        for (int i = 1; i <= exp; i++) {
            result = result * base;
        }

        System.out.println("Result = " + result);
    }
}
// import java.util.Scanner;

// class PowerNumber {
    // public static void main(String[] args) {
        
     //   Create Scanner object to take input
        // Scanner sc = new Scanner(System.in);

     //   Take base input from user
        // System.out.print("Enter base: ");
        // int base = sc.nextInt();

     //   Take exponent input from user
        // System.out.print("Enter exponent: ");
        // int exp = sc.nextInt();

     //   Initialize result to 1 (important for multiplication)
        // int result = 1;

     //   Loop runs 'exp' times
        // for (int i = 1; i <= exp; i++) {
            
       //     Multiply base with result in each iteration
            // result = result * base;
        // }

      //  Display the final result
        // System.out.println("Result = " + result);
    // }
// }
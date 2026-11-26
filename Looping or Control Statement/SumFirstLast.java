/*Question 19: Write a java program to find the sum of the first and last digit of a number.
Input:

Number = 1234

Output:

Sum = 5

Explanation:

First digit = 1
Last digit = 4
Sum = 1 + 4 = 5.*/

import java.util.Scanner;

class SumFirstLast {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Take input
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Find last digit
        int lastDigit = num % 10;

        // Find first digit
        int firstDigit = num;
        while (firstDigit >= 10) {
            firstDigit = firstDigit / 10; // remove last digit
        }

        // Calculate sum
        int sum = firstDigit + lastDigit;

        // Print result
        System.out.println("Sum = " + sum);
    }
}

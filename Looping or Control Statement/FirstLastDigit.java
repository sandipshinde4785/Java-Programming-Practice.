/*Question 18: Write a java program to find the first and last digit of a number.
Input:

Number = 1234

Output:

First Digit = 1
Last Digit = 4

Explanation:

Last digit is found using number % 10.
First digit is found by dividing the number until it becomes a single digit.*/
import java.util.Scanner;

class FirstLastDigit {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Take input
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Find last digit using modulus
        int lastDigit = num % 10;

        // Find first digit
        int firstDigit = num;
         while (firstDigit >= 10) {
            firstDigit = firstDigit / 10; // remove last digit
        }

        // Print results
        System.out.println("First Digit = " + firstDigit);
        System.out.println("Last Digit = " + lastDigit);
    }
}
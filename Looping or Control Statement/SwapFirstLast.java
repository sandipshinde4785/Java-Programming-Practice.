/*Question 20: Write a java program to swap first and last digits of a number.
Input:

Number = 1234

Output:

Swapped Number = 4231

Explanation:

First digit (1) and last digit (4) are interchanged.
Middle digits remain the same.*/
import java.util.Scanner;

class SwapFirstLast {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Take input
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;

        // Find last digit
        int lastDigit = num % 10;

        // Find first digit and count digits
        int firstDigit = num;
        int digits = 0;

        while (firstDigit >= 10) {
            firstDigit = firstDigit / 10;
            digits++;
        }
        digits++; // include last digit

        // Remove first and last digit
        int middle = (original % (int)Math.pow(10, digits - 1)) / 10;

        // Form new number
        int swapped = lastDigit * (int)Math.pow(10, digits - 1)
                    + middle * 10
                    + firstDigit;

        // Print result
        System.out.println("Swapped Number = " + swapped);
    }
}
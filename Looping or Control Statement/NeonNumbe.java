/*Question 26: Write a java program to Check Number Is Neon Number or Not.
Example : A neon number is a number where the sum of digits of the square of the number is equal to the number.
Input:

Number = 9

Output:

Neon Number

Explanation:

9² = 81
8 + 1 = 9
Since the sum equals the number, it is a Neon Number.*/
import java.util.Scanner;

public class NeonNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int square = num * num;  // Step 1: Find square
        int sum = 0;

        // Step 2: Find sum of digits of square
        while (square != 0) {
            int digit = square % 10;
            sum += digit;
            square /= 10;
        }

        // Step 3: Check Neon condition
        if (sum == num) {
            System.out.println("Neon Number");
        } else {
            System.out.println("Not a Neon Number");
        }

       
    }
}
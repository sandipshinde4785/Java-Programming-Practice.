/*Question 17: Write a java program to find all factors of a number.
Input:

Number = 12

Output:

Factors: 1 2 3 4 6 12

Explanation:

A factor divides the number completely without remainder.
All numbers that divide 12 exactly are printed.*/
import java.util.Scanner;

class Factors {
    public static void main(String[] args) {

        // Create Scanner object for input
        Scanner sc = new Scanner(System.in);

        // Take number input
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

       // System.out.print("Factors: ");

        // Loop from 1 to num
        for (int i = 1; i <= num; i++) {

            // Check if i divides num completely
            if (num % i == 0) {
                 System.out.print(i + " "); // print factor
             }
        }
    }
}
/*Question 25: Write a java program to Check Number Is Armstrong Number or Not.

Example : A number is thought of as an Armstrong number if the sum of its own digits raised to the power number of digits gives the number itself.
For example, 0, 1, 153, 370, 371, 407 are three-digit Armstrong numbers and, 1634, 8208, 9474 are four-digit Armstrong numbers and there are many more.
Input:

Number = 153

Output:

Armstrong Number

Explanation:

153 has 3 digits.
1³ + 5³ + 3³ = 1 + 125 + 27 = 153.
Since the result equals the original number, it is an Armstrong Number*/
import java.util.Scanner;

class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int originalNum = num;
        int count = 0;
        int sum = 0;

        // Step 1: Count number of digits
        int temp = num;
        while (temp != 0)  
            count++;Armstrong
            temp /= 10;
        }

        // Step 2: Calculate sum of digits^count
        temp = num;
        while (temp != 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, count);
            temp /= 10;
        }

        // Step 3: Check Armstrong condition
        if (sum == originalNum) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an  Number");
        }

       
    }
}
/* Question 27: Write a java program to Check If a Number Is a Happy Number or Not.
Example : A number is called happy if it leads to 1 after a sequence of steps wherein each step number is replaced by the sum of squares of its digit, that is if we start with Happy Number and keep replacing it with digits square sum, we reach 1.
Input:

Number = 19

Output:

Happy Number

Explanation:

1² + 9² = 82
8² + 2² = 68
6² + 8² = 100
1² + 0² + 0² = 1
Since it reaches 1, it is a Happy Number.

*/
import java.util.Scanner;

public class HappyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = num;

        // Loop until result becomes 1 or 4
        // (4 indicates a cycle → not a happy number)
        while (result != 1 && result != 4) {
            int sum = 0;

            while (result != 0) {
                int digit = result % 10;
                sum += digit * digit;
                result /= 10;
            }

            result = sum;
        }

        if (result == 1) {
            System.out.println("Happy Number");
        } else {
            System.out.println("Not a Happy Number");
        }

        
    }
}

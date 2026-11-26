/*Question 30: Write a java program to display 1 to nth Perfect Number
Input:

n = 2

Output:

6 28

Explanation:

The first perfect number is 6.
The second perfect number is 28.
Both numbers are equal to the sum of their proper divisors*/
import java.util.Scanner;

class Display1tonperfectNumber30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number:");
        int n = sc.nextInt();

        int count = 0;
        int num = 1;

       while (count < n) {
            int sum = 0;

         // check if num is perfect
         for (int i = 1; i <= num / 2; i++) {
              if (num % i == 0) {
                  sum += i;
               }
            }

             if (sum == num) {
               System.out.print(num + " ");
               count++;
            }

          num++;
        }
    }
}
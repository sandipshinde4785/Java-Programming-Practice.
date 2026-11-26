/*Question 36: Write a java program to find HCF (GCD) of two numbers.
Input:

Number1 = 12
Number2 = 18

Output:

HCF = 6

Explanation:

6 is the largest number that divides both 12 and 18 without remainder.
Therefore, HCF is 6.
*/
import java.util.Scanner;

class HCFProgram36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter second number:");
        int b = sc.nextInt();

        int hcf = 1;
        int i = 1;

        while (i <= a && i <= b) {
            if (a % i == 0 && b % i == 0) {
                 hcf = i;
            }
            i++;
        }

        System.out.println("HCF = " + hcf);
    }
}
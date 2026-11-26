/*Question 22: Write a java program to Check Number Is Perfect Number or Not.
Example : perfect number, a positive integer that is equal to the sum of its proper divisors. The smallest perfect number is 6,which is the sum of 1, 2, and 3. Other perfect numbers are 28, 496, and 8,128.
Input:

Number = 6

Output:

Perfect Number

Explanation:

Proper divisors of 6 are 1, 2, and 3.
Sum = 1 + 2 + 3 = 6.
Since the sum equals the number, it is a Perfect Number.

Input:

Number = 10

Output:

Not a Perfect Number

Explanation:

Proper divisors of 10 are 1, 2, and 5.
Sum = 8, which is not equal to 10. */
// import java.util.Scanner;

// class PerfectNumber {
    // public static void main(String[] args) {

//Create Scanner object
        // Scanner sc = new Scanner(System.in);

        //Take input
        // System.out.print("Enter a number: ");
        // int num = sc.nextInt();

        // int sum = 0;

       // Find proper divisors (excluding the number itself)
        // for (int i = 1; i < num; i++) {
            // if (num % i == 0) {
                // sum = sum + i; // add divisor
            // }
        // }

        //Check if sum equals the number
        // if (sum == num) {
            // System.out.println("Perfect Number");
        // } else {
            // System.out.println("Not a Perfect Number");
        // }
    // }
// } 
import java.util.*;
public class PerfectNumber
{ public static void main(String x[])
{ Scanner xyz = new Scanner(System.in);
int no,sum=0,i;
System.out.println("Enter number from keyboard");
no=xyz.nextInt();
i=1;
while(i<no)
{
if(no%i==0)
{ sum = sum + i;
}
i++;
}
String msg= no ==sum ?"Perfect":"Not Perfect";
System.out.println(msg);
}
}

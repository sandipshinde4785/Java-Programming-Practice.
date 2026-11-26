/*
Question 21: Write a Java program to reverse a number without using a loop.
Input:
123

Output:
321

Explanation:
Digits are separated using arithmetic operations and rearranged in reverse order without using loops.

*/
// import java.util.*;
// public class revNumber
// {
  // public static void main (String x[])
   // {
     // Scanner xyz = new Scanner (System.in);
	 // System.out.println("Enter three digit number");
	 // int no=xyz.nextInt();
	 // System.out.printf("Number before reverse %d\n" ,no);
     // no = (no % 10) * 100 + ((no / 10) % 10) * 10 + (no / 100);
	 // System.out.printf("Number after reverse %d\n" ,no);
    // }
// }

import java.util.Scanner;

class ReverseNumber {

    static int reverse(int n, int rev) {
        return (n == 0) ? rev : reverse(n / 10, rev * 10 + n % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = reverse(num, 0);

        System.out.println("Reversed number: " + result);
    }
}
/*
Question 23: Write a Java program to calculate the sum of the first and last digit without using a loop.
Input:
123

Output:
4

Explanation:
First digit = 1
Last digit = 3
Sum = 1 + 3 = 4.

*/





import java.util.*;

public class SumFirstLast
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int num, first, last, sum;

        System.out.println("Enter a three digit number:");
        num = sc.nextInt();

        first = num / 100;
        last = num % 10;

        sum = first + last;

        System.out.println("Sum = " + sum);
    }
}
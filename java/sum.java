/* 
Question 20: Write a Java program to compute the sum of digits of an integer.
Input:
123

Output:
6

Explanation:
Each digit is separated using modulus and division operations.
1 + 2 + 3 = 6.
*/

import java.util.*;                                                                    
public class sum
{
  public static void main(String args[])
  {
    Scanner xyz = new Scanner(System.in);

    int num, digit, sum = 0;

    System.out.println("Enter the value:");
    num = xyz.nextInt();

    digit = num % 10;
    sum = sum + digit;
    num = num / 10;

    digit = num % 10;
    sum = sum + digit;
    num = num / 10;

    digit = num % 10;
    sum = sum + digit;

    System.out.println("Sum = " + sum);
  }
}

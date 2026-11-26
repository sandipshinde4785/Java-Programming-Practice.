/*Question 23: Write a java program to Check Number Is Spy Number or Not.
Example : A number is said to be a Spy number if the sum of all the digits is equal to the product of all digits.
Input:
Number = 1412

Output
Spy Number

Explanation:
Sum = 1 + 4 + 1 + 2 = 8
Product = 1 × 4 × 1 × 2 = 8
Since sum = product = 8, it is a Spy Number.
*/
import java.util.*;

class cheakspy
{
  public static void main(String args[])
  {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter a number: ");
      int num = sc.nextInt();

      int a = num % 10;
      int b = (num / 10) % 10;
      int c = (num / 100) % 10;
      int d = (num / 1000) % 10;

      int sum = a + b + c + d;
      int product = a * b * c * d;

      if(sum == product)
	   {
	    System.out.println("Number is Spy");
	   }
	  else
	   {
	     System.out.println("Number is Not Spy");
	   }
  }
}
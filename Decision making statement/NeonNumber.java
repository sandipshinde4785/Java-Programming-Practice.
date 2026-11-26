/*Question 21: Write a java program to check whether a number is neon or not neon without using loop.
Input:
Number = 9

Output
Neon Number

Explanation:
Square of 9 = 9 × 9 = 81
Sum of digits of 81 = 8 + 1 = 9
Since sum (9) equals the original number (9), it is a Neon Number.
*/
import java.util.Scanner;
 class NeonNumber
{
  public static void main (String args[])
   {
     Scanner xyz = new Scanner (System.in);
	 int num, square, sum;
	 System.out.println("Enter the number");
	 num = xyz.nextInt();
	 
	 square = num * num;
	 sum =(square / 10) + (square % 10);
	 
	 if(sum == num)
	    System.out.println("Neon number");
	 else
	    System.out.println("Not Neon number");
   }
}
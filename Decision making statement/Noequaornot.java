/*Question 13: Write a java program to accept two integers and check whether they are equal or not.
Input:
Number1 = 15
Number2 = 15

Output
Both numbers are equal

Explanation:
If Number1 == Number2, print equal.
Otherwise, print not equal.*/

import java.util.*;
class Noequaornot
{
  public static void main (String []args)
   {
     Scanner sc = new Scanner (System.in);
	 System.out.println("Enter number1");
	 int num1 =sc.nextInt();
	 System.out.println("Enter number2");
	 int num2 = sc.nextInt();
	 if(num1 == num2)
	 {
	  System.out.println("Both numbers are equal");
	 }
	 else
	 {
	  System.out.println("Both numbers are not equal");
	 }
	 
   
   }
}
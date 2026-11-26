/*Question 1: Write a Java program to check whether a number is even or odd.
Input:
Number = 8

Output:
Even

Explanation:
If a number is divisible by 2, it is Even. Otherwise, it is Odd.*/

// class number
// {
  // public static void main (String []args)
  // {
  // int num = 10;
  // if(num%2==0)
  // {
   // System.out.println("number is even");
  // }
  // else
  // {
   // System.out.println("number is odd");
  // }
   // }
// }
import java.util.*;
class number
{
  public static void main (String []args)
  {
  Scanner xyz = new Scanner (System.in);
  int num;
  System.out.println("Enter the number");
  num = xyz.nextInt();
  if(num%2==0)
  {
   System.out.println("number is even");
  }
  else
  {
   System.out.println("number is odd");
  }
   }
}
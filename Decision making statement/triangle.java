/*Question 2: Write a Java program to check whether a triangle is valid or not.
Input:
A = 5, B = 6, C = 7

Output:
Valid Triangle

Explanation:
A triangle is valid if the sum of any two sides is greater than the third side.*/

import java.util.*;
class triangle
{
 public static void main (String []args)
 {
  Scanner sc = new Scanner(System.in);
  int a, b, c;
  System.out.println("Enter the value");
  a = sc.nextInt();
  b = sc.nextInt();
  c = sc.nextInt();
  if(a+b>c)
   {
   System.out.println("triangle is valid");
   }
  else 
  {
  System.out.println("triangle is not valid");
  }
 }

}
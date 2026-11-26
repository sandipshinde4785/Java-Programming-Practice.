/*
Question 3: Write a Java program to check whether a triangle is equilateral, isosceles or scalene.
Input:
A = 5, B = 5, C = 5

Output:
Equilateral

Explanation:
All sides equal ? Equilateral
Two sides equal ? Isosceles
All sides different ? Scalene
*/
import java.util.*;
class Equilateral
{
 public static void main (String[]args)
 {
 Scanner sc = new Scanner(System.in);
  System.out.println("Enter a value");
  int a = sc.nextInt();
  System.out.println("Enter b value");
  int b = sc.nextInt();
  System.out.println("Enter c value");
  int c = sc.nextInt();
  if(a == b && b == c && a == c)
   {
    System.out.println("triangle is equilateral ");
   }
  else if(a == b || b == c || a == c)
  {
    System.out.println("triangle is isosceles");
  }
  else if(a != b && b != c && a != c)
  {
   System.out.println("triangle is  scalene");
  }
 }
}


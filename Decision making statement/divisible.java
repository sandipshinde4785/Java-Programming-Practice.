/*Question 5: Write a Java program to check whether a number is divisible by 5 and 11 or not.
Input:
Number = 55

Output:
Divisible by 5 and 11

Explanation:
If number % 5 == 0 AND number % 11 == 0.
*/
import java.util.*;
class divisible
{
 public static void main (String []args)
 {
  Scanner sc = new Scanner(System.in);
  int a;
  System.out.println("Enter the value");
  a = sc.nextInt();
  if(a%5==0 && a%11==0)
   {
   System.out.println("Divisible by 5 and 11");
   }
  else 
  {
  System.out.println("Not Divisible by 5 and 11");
  }
 }

}
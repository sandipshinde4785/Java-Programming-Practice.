/*Question 4: Write a Java program to check whether a number is positive, negative or zero.
Input:
Number = -5

Output:
Negative

Explanation:
If number > 0 ? Positive
If number < 0 ? Negative
If number = 0 ? Zero
*/
import java.util.*;
class numberponeze
{
 public static void main (String[]args)
 {
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter a value");
   int a = sc.nextInt();
   if(a>0)
    {
     System.out.println("Number is positive ");
    }
   else if(a<0)
    {
     System.out.println("Number is negative");
    }
   else 
    {
     System.out.println("number is zero");
    }
  }
}
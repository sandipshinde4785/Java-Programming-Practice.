/*Question 57: Write a function to print all factors of a given number.

Description: Function accepts one integer parameter. Use a loop from 1 to the number. If number is divisible, print the factor. No return value.
INPUT:
Number: 12

OUTPUT:
1 2 3 4 6 12

EXPLANATION:
For number 12, check divisibility from 1 to 12. If 12 % i == 0, then i is a factor.
 Factors are: 1(12%1=0), 2(12%2=0), 3(12%3=0), 4(12%4=0), 6(12%6=0), 12(12%12=0). Print all these factors. 
 Method: for(int i=1; i<=num; i++) { if(num%i==0) System.out.print(i+" "); }*/
import java.util.Scanner;
class printallfactor57
{
public static void main(String []args)
{
  Scanner sc=new Scanner (System.in);
  System.out.println("Enter the number");
  int num=sc.nextInt();
  cheakdivisibility(num);
  }
  public static void cheakdivisibility(int num)
  {
   for(int i=1; i<=num; i++)
   {
   if(num%i==0)
   {
   System.out.println(i+"");
   }
   
   }
  }
}

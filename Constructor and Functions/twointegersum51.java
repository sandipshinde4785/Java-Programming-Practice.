/*Question 51: Write a function that accepts two integers and prints their sum.

Description: Function takes two numbers as parameters. Calculates sum inside the function. Prints the result. No return type needed.
INPUT:
First Number: 10
Second Number: 20

OUTPUT:
Sum = 30

EXPLANATION:
The function receives two integer parameters a=10 and b=20. Inside function, sum = a + b = 10 + 20 = 30. 
The result is printed directly using System.out.println(). 
In Java, method signature would be: void addNumbers(int a, int b) { System.out.println("Sum = " + (a+b)); }*/
import java.util.Scanner;
class twointegersum51
{
  public static void main (String args[])
  {
  Scanner sc=new Scanner (System.in);
  System.out.println("Enter first number ");
  int a=sc.nextInt();
  System.out.println("Enter Second number ");
  int b=sc.nextInt();
  getsum(a,b);
  }
  public static void getsum(int a,int b )
  {
	 System.out.println("sum = " + (a+b));
  }
  

}
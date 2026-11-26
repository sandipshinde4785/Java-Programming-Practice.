/*Question 55: Write a function that accepts a number and prints its multiplication table up to 10.

Description: Use a loop from 1 to 10. Multiply number with loop variable. Print result inside function.
INPUT:
Number: 3

OUTPUT:
3 x 1 = 3
3 x 2 = 6
3 x 3 = 9
3 x 4 = 12
3 x 5 = 15
3 x 6 = 18
3 x 7 = 21
3 x 8 = 24
3 x 9 = 27
3 x 10 = 30

EXPLANATION:
The function receives num=3. Use for loop from i=1 to i<=10. In each iteration, calculate: result = num * i. Print "3 x i = result".
 Loop runs 10 times generating complete multiplication table.
 Method signature: void printTable(int num) { for(int i=1; i<=10; i++) System.out.println(num+" x "+i+" = "+(num*i)); }*/
import java.util.Scanner;
class multiplicationtable55
{
 public static void main(String []args)
 {
  Scanner sc=new Scanner (System.in);
  System.out.println("Enter number");
  int no=sc.nextInt();
  table(no);
  }
  public static void table(int no)
  {
	 for(int i=1; i<=10; i++) {
	System.out.println(no+" x "+i+" = "+(no*i));  
	 }
	  
  }
 }

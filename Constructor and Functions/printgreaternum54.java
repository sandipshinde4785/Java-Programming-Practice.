/*Question 54: Write a function that accepts two integers and prints the greater number.

Description: Compare both numbers using if-else. Print the greater number. Function does not return anything.
INPUT:
Number 1: 15
Number 2: 25

OUTPUT:
Maximum number is 25

EXPLANATION:
The function receives a=15 and b=25. Compare using if condition: if(a > b) then a is greater, else b is greater.
 Here 15 > 25 is false, so b (25) is the greater number. 
 Print "Maximum number is 25". Method signature: void findGreater(int a, int b) { if(a>b) System.out.println(a); else System.out.println(b); }*/
import java.util.Scanner;
class printgreaternum54
{
 public static void main (String []args)
 {
  Scanner sc=new Scanner (System.in);
  System.out.println("Enter num1");
  int a=sc.nextInt();
   System.out.println("Enter num2");
  int b=sc.nextInt();
  greaternum(a,b);
 }
 public static void greaternum(int a,int b)
 
 {
	if(a>b) {
		System.out.println(a);
     }
   else {
	   System.out.println(b); 
 }
 }
}
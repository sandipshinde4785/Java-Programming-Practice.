/*Question 28: Write a java program to Check Number Is Spy Number or Not.
Example : A number is said to be a Spy number if the sum of all the digits is equal to the product of all digits.
Input:

Number = 1412

Output:

Spy Number

Explanation:

Sum = 1 + 4 + 1 + 2 = 8
Product = 1 × 4 × 1 × 2 = 8
Since sum equals product, it is a Spy Number.*/
import java.util.Scanner;
class cheakspy
{
  public static void main (String[]args)
  {
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter the Number");
	 int n=sc.nextInt();
	 int sum=0;
	 int product=1;
	 
      while (n > 0) {
         int digit = n % 10;   // get last digit
          sum = sum + digit;
          product = product * digit;
          n = n / 10;          // remove last digit
        }
	 if(sum==product){
		 System.out.println("spy Number");
	 }
	 else{
		 System.out.println("Not spy Number");
	 }
	 
  }
}
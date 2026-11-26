/*Question 11: Write a java program to calculate the sum of digits in a number.
Input:

Number = 1234

Output:

Sum of digits = 10

Explanation:

The program separates each digit using modulus (%) and division (/).
Digits are 1, 2, 3, 4 and their sum is 1 + 2 + 3 + 4 = 10.*/

import java.util.Scanner;
class calculate
{
  public static void main (String[]args)
  {
    Scanner sc=new Scanner (System.in);
	System.out.print("Enter the number");
	int num=sc.nextInt();
	int sum = 0;
	while(num>0){
	   sum = sum * (num%10);
	   num = num/10;
	
	}
	System.out.println("   " +sum);
  }

}
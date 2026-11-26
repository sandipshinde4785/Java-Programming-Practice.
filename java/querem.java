/*Question 29: Write a Java program to find quotient and remainder using arithmetic operators.
Input:
Dividend = 20
Divisor = 3

Output:
Quotient = 6
Remainder = 2

Explanation:
The division operator (/) gives the quotient.
The modulus operator (%) gives the remainder.
*/

import java.util.*;

class Querem
{
    public static void main(String args[]) 
	
	{
        Scanner xyz = new Scanner(System.in);

       System.out.println("Enter Dividend:");
        int dividend = xyz.nextInt();

        System.out.println("Enter Divisor:");
        int divisor = xyz.nextInt();

        int quotient = dividend / divisor;
        int remainder = dividend % divisor;

        System.out.println("Quotient = " + quotient);
        System.out.println("Remainder = " + remainder);
    }
}
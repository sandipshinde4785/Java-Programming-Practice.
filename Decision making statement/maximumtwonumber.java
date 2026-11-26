/*Question 17: Write a java program to find the maximum between two numbers.
Input:
Number1 = 45
Number2 = 30

Output
Maximum number = 45

Explanation:
If Number1 > Number2, print Number1.
Otherwise, print Number2.
*/
import java.util.Scanner;
class maximumtwonumber
 {
   public static void main(String[]args)
    {
	  Scanner sc = new Scanner (System.in);
	  System.out.println("Enter the number");
	  int num1 = sc.nextInt();
        
        System.out.print("Enter Number2: ");
        int num2 = sc.nextInt();
        
        if (num1 > num2) {
            System.out.println("Miximum number = " + num1);
        } else {
            System.out.println("Miximum number = " + num2);
        }

	}

 }
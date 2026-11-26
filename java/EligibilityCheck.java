/*Question 52: Write a Java program to check eligibility based on percentage and income.
Input:
Percentage = 78
Income = 180000

Output:
Eligible

Explanation:
Eligibility condition:
Percentage ? 75 and Income < 200000.
Both conditions are satisfied.*/
import java.util.Scanner;

class EligibilityCheck {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Percentage: ");
        double percentage = sc.nextDouble();

        System.out.print("Enter Income: ");
       double income = sc.nextDouble();

       String result = (percentage >= 75 && income < 200000)
                        ? "Eligible"
                        : "Not Eligible";

        System.out.println(result);

       
    }
}
/*Question 28: Write a Java program to calculate the net salary of an employee.
Input:
Basic = 20000
HRA = 10%
DA = 5%
Tax = 2%

Output:
Net Salary = 22600

Explanation:
HRA and DA are calculated as percentages of the basic salary and added to it.
Tax is deducted after adding allowances to compute the final net salary.
*/
import java.util.Scanner;

class NetSalary
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        double hra = basic * 10 / 100;
        double da = basic * 5 / 100;

        double gross = basic + hra + da;

        double tax = gross * 2 / 100;

         double netSalary = (gross > 0) ? gross - tax : 0;

        System.out.println("Net Salary = " + netSalary);
    }
}
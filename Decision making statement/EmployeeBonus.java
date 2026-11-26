/*Question 35: Check whether a given employee is eligible for bonus:

Input: Years of service and salary.
Logic: If service > 5 years, give 5% bonus.
Output: Display bonus amount or no bonus
Input:
Years of Service = 7
Salary = 50000

Output:
Bonus = 2500

Explanation:
If service > 5 years ? 5% bonus
5% of 50000 = 2500
If service ? 5 ? No Bonus*/

import java.util.Scanner;

class EmployeeBonus
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter Years of Service: ");
    int years = sc.nextInt();

    System.out.print("Enter Salary: ");
    double salary = sc.nextDouble();

    if (years > 5)
    {
      double bonus = salary * 0.05;
      System.out.println("Bonus = " + bonus);
    }
    else
    {
      System.out.println("No Bonus");
    }
  }
}
/*Question 30: Write a java program to enter month number between(1-12) and print number of days in month using if else. How to print the number of days in a given month using if else in java programming
Input:
Month = 2

Output
28 or 29 Days

Explanation:
January, March, May, July, August, October, December ? 31 days

April, June, September, November ? 30 days

February ? 28 days (29 in leap year)
*/
import java.util.Scanner;

class MonthDays
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter month number (1-12): ");
    int month = sc.nextInt();

    System.out.print("Enter year: ");
    int year = sc.nextInt();

    if (month == 1 || month == 3 || month == 5 || month == 7 ||
        month == 8 || month == 10 || month == 12)
    {
      System.out.println("31 Days");
    }
    else if (month == 4 || month == 6 || month == 9 || month == 11)
    {
      System.out.println("30 Days");
    }
    else if (month == 2)
    {
      // Leap year check
      if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
      {
        System.out.println("29 Days");
      }
      else
      {
        System.out.println("28 Days");
      }
    }
    else
    {
      System.out.println("Invalid Month Number!");
    }
  }
}
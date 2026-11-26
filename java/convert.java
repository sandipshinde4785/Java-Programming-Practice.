/*
Question 18: Write a Java program to convert days into years, months, and weeks.
Input:
Days = 400

Output:
Years = 1
Months = 1
Weeks = 1

Explanation:
1 year = 365 days.
After subtracting 365 days, the remaining days are divided into months (30 days each) and weeks (7 days each).
*/

class convert
{
  public static void main (String args[])
  {
    int days, years, months, weeks, remdays;
	
    days = Integer.parseInt(args[0]);
    
    years = days / 365;
    remdays = days % 365;

    months = remdays / 30;
    remdays = remdays % 30;

    weeks = remdays / 7;
	
	System.out.println("years = " + years);
	System.out.println("months = " + months);
	System.out.println("weeks = " + weeks);
  }

}
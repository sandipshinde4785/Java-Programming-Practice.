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
class DayConvert
{
    public static void main(String args[])
    {
        int days, years, months, weeks, remDays;

        days = Integer.parseInt(args[0]);

        years = days / 365;
        remDays = days % 365;

        months = remDays / 30;
        remDays = remDays % 30;

        weeks = remDays / 7;

        System.out.println("Years = " + years);
        System.out.println("Months = " + months);
        System.out.println("Weeks = " + weeks);
    }
}
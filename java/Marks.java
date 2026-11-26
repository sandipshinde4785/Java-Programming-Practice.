/*
Question 11: Write a Java program to enter marks of five subjects and calculate total marks and percentage.
Input:
Marks = 70, 75, 80, 65, 60

Output:
Total = 350
Percentage = 70%

Explanation:
Total marks are calculated by adding all five subject marks.
Percentage = Total ÷ 5
*/
class Marks
{
    public static void main(String args[])
    {
        int m1, m2, m3, m4, m5;
        int total;
        double percentage;

        m1 = Integer.parseInt(args[0]);
        m2 = Integer.parseInt(args[1]);
        m3 = Integer.parseInt(args[2]);
        m4 = Integer.parseInt(args[3]);
        m5 = Integer.parseInt(args[4]);

        total = m1 + m2 + m3 + m4 + m5;
        percentage = total / 5.0;

        System.out.println("Total = " + total);
        System.out.println("Percentage = " + percentage + "%");
    }
}
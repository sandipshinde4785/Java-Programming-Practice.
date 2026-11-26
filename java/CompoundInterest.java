/*Question 13: Write a Java program to calculate compound interest.
Input:
Principal = 2000
Rate = 10
Time = 2

Output:
Compound Interest = 420

Explanation:
Compound Interest is calculated using the formula:
CI = P(1 + R/100)^T ? P
After calculation, the compound interest is 420.


*/

class CompoundInterest
{
    public static void main(String args[])
    {
        int principal, rate, time;
        double ci, amount;

        principal = Integer.parseInt(args[0]);
        rate = Integer.parseInt(args[1]);
        time = Integer.parseInt(args[2]);

        amount = principal * Math.pow((1 + rate / 100.0), time);
        ci = amount - principal;

        System.out.println("Compound Interest = " + (int)ci);
    }
}
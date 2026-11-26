/*
Question 12: Write a Java program to calculate simple interest.
Input:
Principal = 1000
Rate = 5
Time = 2

Output:
Simple Interest = 100

Explanation:
Simple Interest formula:
SI = (Principal × Rate × Time) / 100
Applying the formula gives 100.

											
*/
/*

class SimpleInterest 
{
    public static void main(String args[])
    {
        int principal, rate, time;
        int si;

        principal = Integer.parseInt(args[0]);
        rate = Integer.parseInt(args[1]);
        time = Integer.parseInt(args[2]);

        si = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + si);
    }
} */
import java.util.Scanner;

class SimpleInterest 
{
    public static void main(String args[])
    {
        int principal, rate, time;
        int si;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        principal = sc.nextInt();

        System.out.print("Enter Rate: ");
        rate = sc.nextInt();

        System.out.print("Enter Time: ");
        time = sc.nextInt();

        si = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + si);

        sc.close();
    }
}
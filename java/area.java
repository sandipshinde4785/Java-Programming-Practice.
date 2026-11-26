/* Question 4: Write a Java program to enter length and breadth of a rectangle and calculate its area.
Input:
Length = 10
Breadth = 5

Output:
Area = 50

Explanation:
The area of a rectangle is calculated using the formula:
Area = Length × Breadth
So, 10 × 5 = 50

*/

class Area
{
    public static void main(String[] args)
    {
        int length;
        int breadth;

        length = Integer.parseInt(args[0]);
        breadth = Integer.parseInt(args[1]);

        int area = length * breadth;

        System.out.println("Area = " + area);
    }
}














import java.util.Scanner;

class TriangleCheck
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Angle 1: ");
        int a1 = sc.nextInt();

        System.out.print("Enter Angle 2: ");
        int a2 = sc.nextInt();

        System.out.print("Enter Angle 3: ");
        int a3 = sc.nextInt();

        String result = (a1 + a2 + a3 == 180) ? "Valid Triangle" : "Invalid Triangle";

        System.out.println(result);
    }
}






import java.util.Scanner;

class TriangleType
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Side 1: ");
        int s1 = sc.nextInt();

        System.out.print("Enter Side 2: ");
        int s2 = sc.nextInt();

        System.out.print("Enter Side 3: ");
        int s3 = sc.nextInt();

        String result = (s1 == s2 && s2 == s3) ? "Equilateral Triangle" :
                        (s1 == s2 || s2 == s3 || s1 == s3) ? "Isosceles Triangle" :
                        "Scalene Triangle";

        System.out.println(result);
    }
}


import java.util.Scanner;

class NumberCheck
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        String result = (num > 0) ? "Positive" :
                        (num < 0) ? "Negative" :
                        "Zero";

        System.out.println(result);
    }
}



import java.util.Scanner;

class DivisibleCheck
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        String result = (num % 5 == 0 && num % 11 == 0) 
                        ? "Divisible by 5 and 11" 
                        : "Not divisible by 5 and 11";

        System.out.println(result);
    }
}

 
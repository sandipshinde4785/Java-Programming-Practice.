/*
Question 28: Write a java program to find all roots of a quadratic equation using if else. How to find all roots of a quadratic equation using if else in java programming.
Input:
a = 8
b = -4
c = -2

Output:
Root1 = 0.80
Root2 = -0.30

Explanation:
D = (-4)² - 4(8)(-2)
D = 16 + 64 = 80

Since D > 0, two distinct real roots exist.
Roots are calculated using quadratic formula*/
import java.util.Scanner;

class QuadraticRoots
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter value of a: ");
    double a = sc.nextDouble();

    System.out.print("Enter value of b: ");
    double b = sc.nextDouble();

    System.out.print("Enter value of c: ");
    double c = sc.nextDouble();

    double D = (b * b) - (4 * a * c);

    if (D > 0)
    {
      double root1 = (-b + Math.sqrt(D)) / (2 * a);
      double root2 = (-b - Math.sqrt(D)) / (2 * a);

      System.out.printf("Root1 = %.2f\n", root1);
      System.out.printf("Root2 = %.2f\n", root2);
    }
    else if (D == 0)
    {
      double root = -b / (2 * a);
      System.out.printf("Root1 = Root2 = %.2f\n", root);
    }
    
    else
    {
      double real = -b / (2 * a);
      double imag = Math.sqrt(-D) / (2 * a);

      System.out.printf("Root1 = %.2f + %.2fi\n", real, imag);
      System.out.printf("Root2 = %.2f - %.2fi\n", real, imag);
    }
  }
}
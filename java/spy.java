/*Question 26: Write a Java program to check whether a number is a Spy number.
Input:
1412

Output:
Spy Number

Explanation:
A Spy number is a number where the sum of digits equals the product of digits.
Sum = 1 + 4 + 1 + 2 = 8
Product = 1 × 4 × 1 × 2 = 8.
*/
import java.util.*;

class spy
{
  public static void main(String args[])
  {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter a number: ");
      int num = sc.nextInt();

      int a = num % 10;
      int b = (num / 10) % 10;
      int c = (num / 100) % 10;
      int d = (num / 1000) % 10;

      int sum = a + b + c + d;
      int product = a * b * c * d;

      String result = (sum == product) ? "Spy Number" : "Not Spy Number";

      System.out.println(result);
  }
}
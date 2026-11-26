/*Question 32: Write a Java program to check whether a triangle is valid or not using its three angles.
Input:
Angle1 = 60
Angle2 = 60
Angle3 = 60

Output:
Valid Triangle

Explanation:
A triangle is valid only if the sum of all three angles is exactly 180°.
60 + 60 + 60 = 180, so it is valid.
*/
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

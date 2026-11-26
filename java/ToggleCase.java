/*Question 27: Write a Java program to toggle the case of an alphabet using ASCII values.
Input:
a

Output:
A

Explanation:
Lowercase and uppercase letters differ by 32 in ASCII values.
By adding or subtracting 32, the case of the alphabet can be changed.
*/
import java.util.Scanner;

class ToggleCase
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an alphabet: ");
        char ch = sc.next().charAt(0);

        char result = (char)((ch >= 'a' && ch <= 'z') ? ch - 32 : ch + 32);

        System.out.println("Output: " + result);
    }
}

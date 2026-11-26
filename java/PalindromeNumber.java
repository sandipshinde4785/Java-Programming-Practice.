/*Question 25: Write a Java program to check whether a number is palindrome or not.
Input:
121

Output:
Palindrome

Explanation:
A palindrome number remains the same when reversed.
Since 121 reversed is also 121, it is a palindrome.
*/
import java.util.*;

public class PalindromeNumber
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int num, temp, rev = 0, digit;

        System.out.println("Enter a number:");
        num = sc.nextInt();

        temp = num;

        while(num > 0)
        {
            digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }

        if(temp == rev)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}
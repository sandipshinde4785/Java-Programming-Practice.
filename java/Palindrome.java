/*Question 25: Write a Java program to check whether a number is palindrome or not.
Input:
121

Output:
Palindrome

Explanation:
A palindrome number remains the same when reversed.
Since 121 reversed is also 121, it is a palindrome.
*/

import java.util.Scanner;

class Palindrome {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int last = num % 10;
		int mid = (num/10)%10;
		int first =(num/100);
		int sum = (last * 100) + (mid*10) + first;
        String result = (num == sum) ? "Palindrome Number" : "Not Palindrome Number";
        System.out.println(result);
    }
}





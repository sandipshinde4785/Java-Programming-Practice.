/*Question 22: Write a java program to check whether a number is palindrome or not.
Input:
Number = 121

Output
Palindrome Number

Explanation:
Reverse of 121 is 121.
Since original number equals reversed number, it is a Palindrome.
*/
import java.util.Scanner;

class NoPalindrome {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int last = num % 10;
		int mid = (num/10)%10;
		int first =(num/100);
		int sum = (last * 100) + (mid*10) + first;
        if(num == sum)
		 {
		   System.out.println("Number is Palindrome");
		 }
		else
		 {
		   System.out.println("Number is Not Palindrome");
		 }
    }
	
}
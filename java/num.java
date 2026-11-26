/*Question 34: Write a Java program to check whether a number is positive, negative, or zero.
Input:
Number = -8

Output:
Negative

Explanation:
If number > 0 ? Positive
If number < 0 ? Negative
If number = 0 ? Zero
*/
import java.util.Scanner;

class num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        String result = (number > 0) ? "Positive"
                       : (number < 0) ? "Negative"
                       : "Zero";

        System.out.println(result);

        
    }
}import java.util.Scanner;

class ReverseNumber {

    static int reverse(int n, int rev) {
        return (n == 0) ? rev : reverse(n / 10, rev * 10 + n % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = reverse(num, 0);

        System.out.println("Reversed number: " + result);
    }
}
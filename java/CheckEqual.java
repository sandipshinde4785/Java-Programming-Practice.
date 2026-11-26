/*Question 43: Write a Java program to accept two integers and check whether they are equal.
Input:
A = 50
B = 50

Output:
Equal

Explanation:
If both numbers have the same value, they are equal; otherwise, they are not equal*/
import java.util.Scanner;

class CheckEqual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A: ");
        int a = sc.nextInt();

        System.out.print("Enter B: ");
        int b = sc.nextInt();

        String result = (a == b) ? "Equal" : "Not Equal";

        System.out.println(result);

        
    }
}
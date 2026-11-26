/*question 45: Write a Java program to find the minimum between two numbers.
Input:
A = 8
B = 12

Output:
Minimum = 8

Explanation:
The program compares both numbers and prints the smaller one.*/
import java.util.Scanner;

class MinOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A: ");
        int a = sc.nextInt();

        System.out.print("Enter B: ");
        int b = sc.nextInt();

        int min = (a < b) ? a : b;

        System.out.println("Minimum = " + min);

        
    }
}
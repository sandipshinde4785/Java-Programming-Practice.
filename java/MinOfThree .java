/*Question 46: Write a Java program to find the maximum between three numbers.
Input:
A = 6
B = 3
C = 9

Output:
Minimum = 3

Explanation:
The program compares all three numbers using conditional statements and prints the smallest value.*/
import java.util.Scanner;

class MinOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A: ");
        int a = sc.nextInt();

        System.out.print("Enter B: ");
        int b = sc.nextInt();

        System.out.print("Enter C: ");
        int c = sc.nextInt();

        int min = (a < b) 
                  ? (a < c ? a : c) 
                  : (b < c ? b : c);

        System.out.println("Minimum = " + min);

       
    }
}
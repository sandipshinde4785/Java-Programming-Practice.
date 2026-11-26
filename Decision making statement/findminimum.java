/*
Question 15: Write a java program to find the minimum between two numbers.
Input:
Number1 = 8
Number2 = 12

Output
Minimum number = 8

Explanation:
Compare both numbers using if-else.
The smaller value is printed as minimum.
*/
import java.util.Scanner;

class findminimum {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Number1: ");
        int num1 = sc.nextInt();
        
        System.out.print("Enter Number2: ");
        int num2 = sc.nextInt();
        
        if (num1 < num2) {
            System.out.println("Minimum number = " + num1);
        } else {
            System.out.println("Minimum number = " + num2);
        }
        
        
    }
}

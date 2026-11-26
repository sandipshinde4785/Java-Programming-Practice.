/*Question 47: Write a Java program to find the minimum among two numbers.
Input:
A = 14
B = 9

Output:
Maximum = 14

Explanation:
The program compares both numbers and prints the larger value.*/



import java.util.Scanner;

class MaxOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A: ");
        int a = sc.nextInt();

        System.out.print("Enter B: ");
        int b = sc.nextInt();

        int max = (a < b) ? a : b;

        System.out.println("Maximum = " + max);

       
    }
}
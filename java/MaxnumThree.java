/*Question 41: Write a Java program to find the maximum among three numbers.
Input:
A = 10
B = 25
C = 15

Output:
Maximum = 25

Explanation:
The program compares all three numbers using conditional statements and prints the largest value.
*/

import java.util.Scanner;

class MaxnumThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A: ");
        int a = sc.nextInt();

        System.out.print("Enter B: ");
        int b = sc.nextInt();

        System.out.print("Enter C: ");
        int c = sc.nextInt();

        int max = (a > b) 
                  ? (a > c ? a : c) 
                  : (b > c ? b : c);

        System.out.println("Maximum = " + max);

        
    }
}
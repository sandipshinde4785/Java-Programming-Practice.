/*
Question 51: Write a Java program to find the middle value among three distinct integers using ternary operator.
Input:
p = 10
q = 20
r = 15

Output:
Middle Number = 15

Explanation:
The middle number is the value that lies between the other two numbers.
Here, 15 lies between 10 and 20.*/
import java.util.Scanner;

class MiddleNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter p: ");
        int p = sc.nextInt();

        System.out.print("Enter q: ");
        int q = sc.nextInt();

        System.out.print("Enter r: ");
        int r = sc.nextInt();

        int middle = (p > q)
                     ? (p < r ? p : (q > r ? q : r))
                     : (p > r ? p : (q < r ? q : r));

        System.out.println("Middle Number = " + middle);

        
    }
}
/*
Question 14: Write a Java program to swap two numbers using a third variable.
Input:
A = 5
B = 10

Output:
A = 10
B = 5

Explanation:
A temporary variable is used to store one value while swapping the numbers.
*/

class SwapNumbers
{
    public static void main(String args[])
    {
        int A, B, temp;

        A = Integer.parseInt(args[0]);
        B = Integer.parseInt(args[1]);

        temp = A;
        A = B;
        B = temp;

        System.out.println("A = " + A);
        System.out.println("B = " + B);
    }
}
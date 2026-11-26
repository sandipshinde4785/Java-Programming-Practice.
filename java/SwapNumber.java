/*Question 15: Write a Java program to swap two numbers without using a third variable.
Input:
A = 4
B = 7

Output:
A = 7
B = 4

Explanation:
Swapping is done using arithmetic operations such as addition and subtraction without using an extra variable.
*/

class SwapNumber
{
    public static void main(String[] args)
    {
        int A;
        int B;

        A = Integer.parseInt(args[0]);
        B = Integer.parseInt(args[1]);

        A = A + B;
        B = A - B;
        A = A - B;

        System.out.println("A = " + A);
        System.out.println("B = " + B);
    }
}
/*
Question 16: Write a Java program to print the ASCII value of a given character
Input:
Character = A

Output:
ASCII value = 65

Explanation:
Every character has a unique ASCII value. When a character is typecast to an integer, its ASCII value is obtained. The ASCII value of 'A' is 6
*/

/*
class AsciiValue
{
    public static void main(String[] args)
    {
        char ch;
        int ascii;

        ch = args[0].charAt(0);   
        ascii = (int) ch;        

        System.out.println("Character = " + ch);
        System.out.println("ASCII value = " + ascii);
    }
}*/
import java.util.Scanner;

class AsciiValue 
{
    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        int ascii = (int) ch;

        System.out.println("ASCII value = " + ascii);
    }
}
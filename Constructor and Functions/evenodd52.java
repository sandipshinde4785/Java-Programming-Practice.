/*Question 52: Write a function that accepts one integer and prints whether the number is Even or Odd.

Description: Use modulo operator %. If number % 2 == 0, print Even. Otherwise, print Odd. No return value used.
INPUT:
Number: 7

OUTPUT:
Number is Odd

EXPLANATION:
The function receives parameter num=7. Check condition: 7 % 2 = 1 (not 0). Since remainder is 1 (not 0), the number is odd.
 Print "Number is Odd". Method signature: void checkEvenOdd(int num) { if(num%2==0) System.out.println("Number is Even"); 
 else System.out.println("Number is Odd"); }*/
import java.util.Scanner;

class evenodd52
{
    public static void main(String[] args)
    {
      Scanner sc = new Scanner(System.in);
  System.out.println("Enter number ");
     int num = sc.nextInt();
     checkEvenOdd(num);
    }

    public static void checkEvenOdd(int num)
    {
     if(num % 2 == 0)
     {
       System.out.println("Number is Even");
      }
      else
        {
          System.out.println("Number is Odd");
        }
    }
}
 
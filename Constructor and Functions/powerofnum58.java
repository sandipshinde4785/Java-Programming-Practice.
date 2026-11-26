/*Question 58: Write a function to calculate power of a number using a loop.

Description: Pass base and exponent to the function. Multiply base repeatedly using a loop. Print the final result inside the function.
INPUT:
Base: 2, Exponent: 4

OUTPUT:
2 raised to power 4 is 16

EXPLANATION:
Power calculation: 2^4 means multiply 2 four times: 2*2*2*2 = 16. Use loop from i=1 to exponent: result = result * base in each iteration.
 Start with result=1. After 4 iterations: 1*2=2, 2*2=4, 4*2=8, 8*2=16. Final result = 16. Method: int result=1; 
 for(int i=0; i<exp; i++) result *= base; System.out.println(result);*/
 
 import java.util.Scanner;

class powerofnum58{

    
    void power(int base, int exp) {

        int result = 1;

        for(int i = 0; i < exp; i++) {
            result = result * base;
        }

        System.out.println(base + " raised to power " + exp + " is " + result);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Base: ");
        int base = sc.nextInt();

        System.out.print("Enter Exponent: ");
        int exp = sc.nextInt();

        
        powerofnum58 obj = new powerofnum58();

        
        obj.power(base, exp);

     
    }
}
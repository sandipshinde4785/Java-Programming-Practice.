/*Question 37: Write a java program to find LCM of two numbers.
Input:

Number1 = 12
Number2 = 18

Output:

LCM = 36

Explanation:

LCM is the smallest number that is divisible by both 12 and 18.
36 is divisible by both numbers*/
import java.util.Scanner;

class LCMOfTwoNumber37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter number1");
        int a = sc.nextInt();
        System.out.println("Enter number2");
        int b = sc.nextInt();
        
       
        int max = (a > b) ? a : b;
        int lcm = max;

        
        while (true) {
            if (lcm % a == 0 && lcm % b == 0) {
                break;
            }
            lcm++;
        }
        
        System.out.println("LCM: " + lcm);
    }
}
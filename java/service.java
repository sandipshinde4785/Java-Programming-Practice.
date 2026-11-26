/*Question 56: Problem Statement First
The chef has to travel to another place. For this, he can avail any one of two cab services.
? The first cab service charges XX rupees.
? The second cab service charges YY rupees.
The chef wants to spend the minimum amount of money. Which cab service should the Chef take?
Input Format
? The first and only line of each test case contains two integers XX and YY - the prices of first and second cab services respectively.

Output Format
For each test case, output FIRST if the first cab service is cheaper, output SECOND if the second cab service is cheaper, output ANY if both cab services have the same price.
You may print each character of FIRST, SECOND and ANY in uppercase or lowercase (for example, any, aNy, Any will be considered identical).
Constraints
1<=T<=100
1<X<Y<=100
*/
import java.util.Scanner;
class service {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value");
        int T = sc.nextInt(); 

        while (T-- > 0) {
            int X = sc.nextInt(); 
            int Y = sc.nextInt(); 

            if (X < Y) {
                System.out.println("FIRST");
            } else if (Y < X) {
                System.out.println("SECOND");
            } else {
                System.out.println("ANY");
            }
        }
    }
}
/*Question 19: Given a score out of 100, print Excellent (?90), Good (?75), Average (?50), Poor (< 50) — using nested ternary operators.
Input:
Score = 82

Output:
Good

Explanation:
82 is greater than 75 but less than 90, so the grade is "Good".
Nested ternary operators are used instead of multiple if-else statements.
*/
import java.util.Scanner;
class nestedternary
 {
   public static void main(String[]args)
    {
	  Scanner sc = new Scanner (System.in);
	  System.out.println("Enter Score");
	  int Score = sc.nextInt();
	   String result = (Score == 100) && (Score >= 90) ? "Excellent" :(Score >= 75) ? "Good" : (Score >=50) ? "Average" :  "poor" ;
	   System.out.println(result);
	}
 
 }

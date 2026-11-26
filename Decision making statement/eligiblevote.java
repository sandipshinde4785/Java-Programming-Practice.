/*Question 12: Write a java program to read the age of a candidate and determine whether he is eligible to cast his/her own vote.
Input:
Age = 18

Output
Eligible to vote

Explanation:
According to voting rules, a person must be at least 18 years old to vote.
If age ? 18 ? Eligible
Otherwise ? Not Eligible
*/
import java.util.*;
class  eligiblevote
{
 public static void main (String []args)
  {
    Scanner sc = new Scanner (System.in);
    System.out.println("Enter candidate age");
	int a = sc.nextInt();
	if (a>=18)
	{
	  System.out.println("candidate eligible for vote");
	}
	else
	 {
	  System.out.println("candidate Not eligible for vote");
	 }
  }
}

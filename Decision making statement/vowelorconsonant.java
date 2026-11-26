/*Question 9: Write a java program to input any alphabet and check whether it is vowel or consonant.
Input:
Character = e

Output:
Vowel

Explanation:
Vowels: a, e, i, o, u.*/
import java.util.*;
class vowelorconsonant
{
 public static void main(String []args)
 {
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter the character");
   char c = sc.nextLine().charAt(0);
   if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U')
    {
	 System.out.println("vowel");
	}
   else
   {
    System.out.println("consonant");
   }
 }

}
/*Question 10: Write a java program to input any character and check whether it is alphabet, digit or special character.
Input:
Character = 5

Output:
Digit

Explanation:
Check ASCII ranges.
*/
import java.util.*;
class alphabetdigitspecialcharacter
{
  public static void main (String []args)
   {
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter the character");
  char c = sc.nextLine().charAt(0);
  if(c>=65 && c<=122)
   {
   System.out.println("Alphabet");
   }
  else if(c>=48 && c<=57)
   {
    System.out.println("digit");
   }
  else
  {
    System.out.println("special character");
  }
 }
}
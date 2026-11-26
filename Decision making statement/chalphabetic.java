/*Question 6: Write a Java program to check whether a character is alphabetic or not.
Input:
Character = A

Output:
Alphabet

Explanation:
If character lies between A–Z or a–z.
*/
import java.util.*;
class chalphabetic
{
  public static void main (String []args)
   {
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter the character");
  char c = sc.nextLine().charAt(0);
  if(c>65 && c<122)
   {
   System.out.println("Alphabet");
   }
  else 
  {
  System.out.println("Invalid character");
  }
 }

} 

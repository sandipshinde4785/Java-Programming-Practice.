/*Question 24: Write a java program to check whether a character is uppercase or lowercase alphabet.
Input:
Character = A

Output
Uppercase Alphabet

Explanation:
Character 'A' lies between 'A' and 'Z', so it is uppercase.
*/
import java.util.Scanner;
class cheakalphabet
 {
   public static void main(String []args)
    {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter the character");
      char c = sc.nextLine().charAt(0);
      if(c>=65 && c<=95)
       {
          System.out.println("uppercase");
        }
	  else if(c>=97 && c<=122)
	  {
	      System.out.println("lowercase");
	  }
	
	}   
 } 
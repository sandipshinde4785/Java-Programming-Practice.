/*9. Compare Two Strings
Problem Statement
Create class CompareString with methods:
void setStrings(String s1, String s2)
boolean isEqual()
Method Description
void setStrings(String s1, String s2)
Accepts two strings.
boolean isEqual()
Compares both strings and returns true if same.
Example
Input:
 "java", "java"
Output:
 true
*/
import java.util.Scanner;
class CompareString{
 String str1,str2;
 
  void setString(String str1, String str2){
	  this.str1=str1;
	  this.str2=str2;
  }
  boolean isEqual(){
	  return str1.equals(str2);
  }
 
 
}
public class comparetwostring9{
  public static void main (String[]args)
  {
	  
   Scanner sc=new Scanner (System.in);
   System.out.println("First string :");
   String str1 = sc.nextLine();
   System.out.println("Second string :");
   String str2 = sc.nextLine();
    CompareString c=new CompareString();
	c.setString(str1, str2);

     System.out.println("Result :");   
     System.out.println(c.isEqual());
  }
}

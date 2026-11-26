/*17. Sort Characters in String
Class Name: SortString
Methods:
void setString(String str)
String sortCharacters()
Description
Arrange characters alphabetically.
Example
Input:
 "dcba"
Output:
 "abcd"*/
 
import java.util.Scanner;
import java.util.Arrays;
class SortString{
  String str;
  
  
  public void setString(String str)
  {
   this.str=str;
  }
  String sortCharacters() {
        char[] arr = str.toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
	

}
public class SortCharactersinString17{
 public static void main (String[]args)
 {
   Scanner sc=new Scanner(System.in);
   String str=sc.next();
   SortString s=new SortString();
   s.setString(str);
 System.out.println(s.sortCharacters());
 }
}
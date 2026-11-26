/*16. Remove Duplicate Characters
Class Name: RemoveDuplicate
Methods:
void setString(String str)
String removeDuplicateCharacters()
Description
Removes repeated characters from string.
Example
Input:
 "programming"
Output:
 "progamin"
*/
import java.util.Scanner;
class RemoveDuplicate{
  String str;
  
  
  void setString(String str){
   this.str=str;
  }
 String removeDuplicateCharacters() {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (result.indexOf(ch) == -1) {
                result += ch;
            }
        }

        return result;
    }    

}
public class RemoveDuplicateCharacters16{
 public static void main(String[]args)
 {
  Scanner sc=new Scanner (System.in);
  String str=sc.next();
  RemoveDuplicate r=new RemoveDuplicate();
     r.setString(str);

    System.out.println(r.removeDuplicateCharacters());
  
 }
}
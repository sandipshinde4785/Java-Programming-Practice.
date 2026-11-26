/*15. Replace Character
Class Name: ReplaceCharacter
Methods:
void setData(String str, char oldCh, char newCh)
String replaceCharacter()
Description
Replace old character with new character.
Example
Input:
 "java", 'a', 'o'
Output:
 "jovo"
*/
import java.util.Scanner;
class Replacecharacter{
String str;
char oldch;
char newch;  

void setData(String str, char oldch, char newch){
      this.str = str;
	  this.oldch = oldch;
	  this.newch= newch;
}

 
   String replaceCharacter() {
        return str.replace(oldch, newch);
	}
  }
public class Replacecharacter15
{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 	 String str=sc.next();
	 char oldch = sc.next().charAt(0);
	 char newch = sc.next().charAt(0);
     Replacecharacter r=new Replacecharacter();
         r.setData(str, oldch, newch);

        System.out.println(r.replaceCharacter());
}
}


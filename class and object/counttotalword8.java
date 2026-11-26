/*8. Count Total Words
Problem Statement
Create class WordCount with methods:
void setString(String str)
int getWordCount()
Method Description
void setString(String str)
Accepts sentence.
int getWordCount()
Counts total words and returns count.
Example
Input: "Java is easy"
Output: 3
*/
import java.util.Scanner;
class  WordCount{
 String str;
 
 
 public void setString(String str){
   this.str=str;
 }
 
 
  int getWordCount() {

        if (str == null || str.trim().isEmpty()) {
            return 0;
        }

        String words[] = str.trim().split("\\s+");

        return words.length;
    }
}
public class counttotalword8{
  public static void main (String[]args)
  {
   Scanner sc=new Scanner (System.in);
   String input = sc.nextLine();
    WordCount c=new WordCount();
	c.setString(input);

        
     System.out.println(c.getWordCount());
  }
}
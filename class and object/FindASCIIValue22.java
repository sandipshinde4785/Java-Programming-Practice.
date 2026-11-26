/*22. Find ASCII Value
Class Name: ASCIIValue
Methods:
void setCharacter(char ch)
int getASCII()
Example
Input:
 'A'
Output:
 65*/
import java.util.Scanner;
class ASCIIValue{
char ch;


void setCharacter(char ch){
  this.ch=ch;
}
int getASCII() {
        return (int) ch;
    }

} 
public class  FindASCIIValue22{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         char ch= sc.next().charAt(0);
        ASCIIValue obj = new ASCIIValue();
         obj.setCharacter(ch);

        System.out.println(obj.getASCII());

       
    }
}
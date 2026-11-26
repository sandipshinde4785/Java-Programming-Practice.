/*12. Remove Spaces from String
Class Name: RemoveSpaces
Methods:
void setString(String str)
String removeSpace()
Description
Remove all spaces from string.
Example
Input: "Java Programming"
Output: "JavaProgramming"
*/
import java.util.Scanner;
class RemoveSpaces
{
    String str;

    void setString(String str)
    {
        this.str = str;
    }

    String removeSpace()
    {
        return str.replace(" ", "");
    }
}

 public class Removespace12
{
    public static void main(String args[])
    {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
        String str = sc.nextLine();
        RemoveSpaces r = new RemoveSpaces();

        r.setString(str);

        System.out.println(r.removeSpace());
    }
}
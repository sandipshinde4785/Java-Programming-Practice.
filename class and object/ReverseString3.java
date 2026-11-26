/*3. Reverse String
Problem Statement
Create class ReverseString with methods:
void setString(String str)
String getReverse()
Method Description
void setString(String str)
Stores string into variable.
String getReverse()
Returns reverse of string.
Example
Input: "Java"
Output: "avaJ"
Explanation
Characters are printed from last to first.
*/
import java.util.Scanner;
class ReverseString {

    String str;

    public void setString(String str) {
        this.str = str;
    }

    public String getReverse() {

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        return rev;
    }
}

public class ReverseString3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String:");
        String input = sc.nextLine();
        ReverseString rs = new ReverseString();

        rs.setString(input);

        String result = rs.getReverse();

        System.out.println("Reverse String = " + result);
    }
}
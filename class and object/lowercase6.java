/*6. Convert String to Lowercase
Problem Statement
Create class LowerCaseConvert with methods:
void setString(String str)
String getLowerCase()
Method Description
void setString(String str)
Accepts string.
String getLowerCase()
Converts uppercase letters into lowercase.
Example
Input: "JAVA"
Output: "java"
*/
import java.util.Scanner;

class LowerCaseConvert {
    String str;

    void setString(String str) {
        this.str = str;
    }

    String getLowerCase() {
        return str.toLowerCase();
    }
}

public class lowercase6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
       System.out.println("Before lowercase string");
        String input = sc.nextLine();

        LowerCaseConvert obj = new LowerCaseConvert();

        obj.setString(input);

        System.out.println("After lowercase string");
        System.out.println(obj.getLowerCase());
    }
}
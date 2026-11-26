/*5. Convert String to Uppercase
Problem Statement
Create class UpperCaseConvert with methods:
void setString(String str)
String getUpperCase()
Method Description
void setString(String str)
Stores string.
String getUpperCase()
Converts lowercase letters into uppercase and returns result.
Example
Input: "java"
Output: "JAVA"
*/
import java.util.Scanner;

class UpperCaseConvert {
    String str;

    void setString(String str) {
        this.str = str;
    }

    String getUpperCase() {
        return str.toUpperCase();
    }
}

public class StringtoUppercase {
    public static void main(String[] args) {
		System.out.println("before string");
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        UpperCaseConvert obj = new UpperCaseConvert();

        obj.setString(input);
         System.out.println("After Uppercase string");
        System.out.println(obj.getUpperCase());
    }
}
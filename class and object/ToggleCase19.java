/*19. Toggle Case
Class Name: ToggleCase
Methods:
void setString(String str)
String toggle()
Description
Convert uppercase to lowercase and lowercase to uppercase.
Example
Input:
 "JaVa"
Output:
 "jAvA"
*/
import java.util.Scanner;

class ToggleCase {
    String str;

    void setString(String str) {
        this.str = str;
    }
    String toggle() {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                result += (char)(ch + 32); // Uppercase to lowercase
            } else if (ch >= 'a' && ch <= 'z') {
                result += (char)(ch - 32); // Lowercase to uppercase
            } else {
                result += ch; // Keep other characters unchanged
            }
        }

        return result;
    }
}

public class ToggleCase19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        ToggleCase t = new ToggleCase();
        t.setString(str);
      System.out.println(t.toggle());

    }
}
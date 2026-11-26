/*21. Count Lowercase Letters
Class Name: LowerCaseCount
Methods:
void setString(String str)
int getLowerCaseCount()
Example
Input:
 "JaVA"
Output:
 1*/
import java.util.Scanner;

class LowerCaseCount {
    String str;

    void setString(String str) {
        this.str = str;
    }

    int getlowerCaseCount() {
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                count++;
            }
        }

        return count;
    }
}

public class Stringtolowercasecount21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        LowerCaseCount obj = new LowerCaseCount();
        obj.setString(input);

        System.out.println(obj.getlowerCaseCount());

       
    }
}
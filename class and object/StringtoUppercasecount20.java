/*20. Count Uppercase Letters
Class Name: UpperCaseCount
Methods:
void setString(String str)
int getUpperCaseCount()
Example
Input:
 "JaVA"
Output:
 3*/
 import java.util.Scanner;

class UpperCaseCount {
    String str;

    void setString(String str) {
        this.str = str;
    }

    int getUpperCaseCount() {
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                count++;
            }
        }

        return count;
    }
}

public class StringtoUppercasecount20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        UpperCaseCount obj = new UpperCaseCount();
        obj.setString(input);

        System.out.println(obj.getUpperCaseCount());

       
    }
}
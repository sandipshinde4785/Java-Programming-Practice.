/*11. Count Digits in String
Class Name: DigitCount
Methods:
void setString(String str)
int getDigitCount()
Description
Count total numeric digits present in string.
Example
Input: "Java123"
Output: 3
*/
import java.util.Scanner;

class DigitCount{
    String str;

    void setString(String str) {
        this.str = str;
    }

    int getDigitCount() {

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            if (Character.isDigit(str.charAt(i))) {
                count++;
            }
        }

        return count;
    }
}

public class digitcount11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        DigitCount d = new DigitCount();

        d.setString(str);

        System.out.println(d.getDigitCount());
    }
}
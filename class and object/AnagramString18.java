/*18. Check Anagram String
Class Name: AnagramCheck
Methods:
void setStrings(String s1, String s2)
boolean isAnagram()
Description
Checks whether both strings contain same characters.
Example
Input:
 "listen", "silent"
Output:
 true*/
import java.util.Scanner;

class AnagramCheck {
    String s1, s2;

    void setStrings(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
    }

    boolean isAnagram() {
        if (s1.length() != s2.length()) {
            return false;
        }

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);

            int count1 = 0;
            int count2 = 0;

            for (int j = 0; j < s1.length(); j++) {
                if (s1.charAt(j) == ch) {
                    count1++;
                }
                if (s2.charAt(j) == ch) {
                    count2++;
                }
            }

            if (count1 != count2) {
                return false;
            }
        }

        return true;
    }
}

public class AnagramString18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        String s1 = sc.next();
        String s2 = sc.next();

        AnagramCheck a = new AnagramCheck();
        a.setStrings(s1, s2);

        System.out.println(a.isAnagram());

       
    }
}
 
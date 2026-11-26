/*4. Check Palindrome String
Problem Statement
Create class PalindromeCheck with methods:
void setString(String str)
boolean isPalindrome()
Method Description
void setString(String str)
Accepts string input.
boolean isPalindrome()
Checks whether string is palindrome or not and returns true or false.
Example
Input: "madam"
Output: true
Explanation
Original and reverse strings are same.
*/
import java.util.Scanner;

class ReverseString {

    String str;

    // Store String
    public void setString(String str) {
        this.str = str;
    }

    // Reverse String
    public String getReverse() {

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        return rev;
    }
    public boolean isPalindrome() {

        String rev = getReverse();

        if (str.equalsIgnoreCase(rev)) {
            return true;
        } else {
            return false;
        }
    }
}

public class PalindromeString3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String:");
        String input = sc.nextLine();

        ReverseString rs = new ReverseString();

        rs.setString(input);

        String result = rs.getReverse();

        System.out.println("Reverse String = " + result);

        
        if (rs.isPalindrome()) {
            System.out.println("Palindrome String");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}

/*Question 40: Write a Java program to check whether a character is an alphabet, digit, or special character.
Input:
Character = @

Output:
Special Character

Explanation:
If character is between A–Z or a–z ? Alphabet
If between 0–9 ? Digit
Otherwise ? Special Character*/

import java.util.Scanner;

class CharacterCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        String result = ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) 
                        ? "Alphabet"
                        : (ch >= '0' && ch <= '9') 
                        ? "Digit"
                        : "Special Character";

        System.out.println(result);

       
    }
}
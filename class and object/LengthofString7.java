/*7. Find Length of String
Problem Statement
Create class StringLength with methods:
void setString(String str)
int getLength()
Method Description
void setString(String str)
Stores string.
int getLength()
Returns total number of characters in string.
Example
Input: "Programming"
Output: 11
*/
import java.util.Scanner;

class Stringlength {
    String str;

    void setString(String str) {
        this.str = str;
    }

    int getLength() {
         return str.length();
    }
}

public class LengthofString7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
      
        String input = sc.nextLine();

        Stringlength obj = new Stringlength();

        obj.setString(input);

        
        System.out.println(obj.getLength());
    }
}



// import java.util.Scanner;

// class Stringlength {
    // String str;

    // void setString(String str) {
        // this.str = str;
    // }

    // int getLength() {
        // return str.length();
    // }
// }

// public class LengthofString7 {
    // public static void main(String[] args) {

        // Scanner sc = new Scanner(System.in);

        // String input = sc.nextLine();

        // Stringlength obj = new Stringlength();

        // obj.setString(input);

        // System.out.println(obj.getLength());
    // }
// }
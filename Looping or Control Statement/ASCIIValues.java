/*Question 15: Write a java program to print all ASCII characters with their values.
Input:

No input required

Output (Sample):

A = 65
B = 66
...

Explanation:

The program uses a loop from 0 to 127.
Each number is converted to its corresponding character and printed.

*/
// class ASCIIValues {
    // public static void main(String[] args) {

        // for (int i = 65;  i <= 127; i++) {
            // System.out.println((char)i + " = " + i);
        // }

    // }
// }

import java.util.Scanner;

class ASCIIValues {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting ASCII value: ");
        int start = sc.nextInt();

        System.out.print("Enter ending ASCII value: ");
        int end = sc.nextInt();

        for (int i = start; i <= end; i++) {
            System.out.println((char)i + " = " + i);
        }
    }
}
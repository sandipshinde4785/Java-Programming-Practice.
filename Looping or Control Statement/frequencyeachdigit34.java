/*Question 34: Write a java program to find the frequency of each digit in a given integer.
Input:

Number = 112233

Output:

1 occurs 2 times
2 occurs 2 times
3 occurs 2 times

Explanation:

The program counts how many times each digit appears in the number.
Each digit is extracted and its count is increase*/
import java.util.Scanner;

class frequencyeachdigit34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number:");
        int num = sc.nextInt();

        int count[] = new int[10]; // for digits 0–9

        // count digits
        while (num > 0) {
            int digit = num % 10;
            count[digit]++;
            num = num / 10;
        }

        // print result
        for (int i = 0; i < 10; i++) {
            if (count[i] > 0) {
                System.out.println(i + " occurs " + count[i] + " times");
            }
        }
    }
}

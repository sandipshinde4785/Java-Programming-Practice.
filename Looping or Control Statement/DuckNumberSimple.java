/*Question 31: Write a java program to display 1 to nth Duck Number.
Input:

n = 5

Output:

10 20 30 40 50

Explanation:

Duck numbers contain zero inside the number.
The first five Duck Numbers are 10, 20, 30, 40, and 50.*/
import java.util.Scanner;

class DuckNumberSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {
            System.out.print(i * 10 + " ");
        }
    }
} 
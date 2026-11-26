/*Question 10: Write a java program to count the number of digits in a number
Input:

Number = 12345

Output:

Number of digits = 5

Explanation:

The program divides the number by 10 repeatedly until it becomes 0.
Each division reduces one digit, and a counter keeps track of total digits.*/
import java.util.Scanner;
class countdigit
{
  public static void main (String []args)
  {
    Scanner sc=new Scanner (System.in);
	System.out.println("Enter number");
	int n=sc.nextInt();
	int cnt=0;
	int a=0;
	while(n>0){
	 a=n%10;
	cnt++;
	
	}
	// n--;
	// cnt=cnt+a;
	System.out.println(" " +cnt);
  }
}
// import java.util.Scanner;

// class CountDigit {
    // public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        
        // System.out.print("Enter number: ");
        // int n = sc.nextInt();
        
        // int count = 0;

        // while (n > 0) {
            // n = n / 10;   // remove last digit
            // count++;      // increase count
        // }

        // System.out.println("Number of digits = " + count);
    // }
// }
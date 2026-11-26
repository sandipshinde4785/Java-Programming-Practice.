/*Question 23: Write a java program to Check Number Is Duck Number or Not.
Example : A Duck number is a positive number which has zeroes present in it, For example 3210, 8050896, 70709 are all Duck numbers.
Please note that a number with only leading 0s is not considered a Duck Number.
For example, numbers like 035 or 0012 are not considered as Duck Numbers.
Input:

Number = 3210

Output:

Duck Number

Explanation:

The number contains zero and does not start with zero.
Therefore, it is a Duck Number*/
		// import java.util.Scanner;

		// class DuckNumber {
			// public static void main(String[] args) {

				//Create Scanner object
				// Scanner sc = new Scanner(System.in);

				 //Take input as String (important to check leading zero)
				// System.out.print("Enter a number: ");
				// String num = sc.nextLine();

				//Check if number starts with 0
				// if (num.charAt(0) == '0') {
					// System.out.println("Not a Duck Number");
					// return;
				// }

				// boolean isDuck = false;

				//Check for zero in the number
				// for (int i = 0; i < num.length(); i++) {
					// if (num.charAt(i) == '0') {
						// isDuck = true;
						// break;
					// }
				// }

				//Print result
				// if (isDuck) {
					// System.out.println("Duck Number");
				// } else {
					// System.out.println("Not a Duck Number");
				// }
			// }
		// }
import java.util.*;
public class  DuckNumber
{ public static void main(String x[])
{ Scanner xyz = new Scanner(System.in);
int no,rem;
System.out.println("Enter the number");
no=xyz.nextInt();
boolean flag=false;
while(no!=0)
{ rem = no % 10;
no = no /10;
if(rem==0)
{ flag=true;
break;
}
}
if(flag)
{ System.out.println("Number is duck");
}
else{
System.out.println("Number is not duck");
}
}
}
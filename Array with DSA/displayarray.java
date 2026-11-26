/*Question 1: Write a Java program to input an array & display it.
Input:
Array Size = 5
Array Elements = 10 20 30 40 50
Output:
10 20 30 40 50
Explanation:
? First, we take the size of the array from the user.
? Then, elements are entered one by one into the array.
? Finally, using a loop, we display all elements in the same order they were entered.*/

import java.util.Scanner;
public class displayarray
{  
   
  static int a[];
  public static void main(String x[])
  {   Scanner xyz  = new Scanner(System.in);
     a = new int[5]; 
     System.out.println("Enter values in array");
	 for(int i=0; i<a.length; i++)
	 {
		   a[i]=xyz.nextInt();
	 }
	 // System.out.println("display array values");
	 // for(int i=0; i<a.length; i++)
	 // { System.out.printf("\t",a[i]);
	 // }
  }
}

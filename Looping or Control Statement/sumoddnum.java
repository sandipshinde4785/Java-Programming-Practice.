/*Question 8: Write a java program to find the sum of all odd numbers between
Input:

n = 10

Output:

Sum = 25

Explanation:

Odd numbers between 1 and 10 are 1, 3, 5, 7, 9.
Their sum is 1 + 3 + 5 + 7 + 9 = 25.*/
import java.util.Scanner;
class sumoddnum
{
  public static void main (String[]args)
  {
    Scanner sc=new Scanner (System.in);
	System.out.println("Enter number");
	int n=sc.nextInt();
	// int i=0 ;
	int cnt = 0;
    while(n>0){
	   
	   if(n%2!=0){
	   
	   cnt=cnt+n;
	  
	   }
	    n--;
	   
   } 
  System.out.print(" " +cnt);  
  }
}


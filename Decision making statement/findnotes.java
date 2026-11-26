/*Question 25: Write a java program to find the total number of notes in a given amount.
Input:
Amount = 2528

Output
500 = 5
100 = 0
50 = 0
20 = 1
10 = 0
5 = 1
2 = 1
1 = 1

Explanation:
The amount is divided starting from the highest denomination to the lowest to calculate the number of notes.
*/
import java.util.Scanner;
class findnotes
{
  public static void main(String []args)
   {
     Scanner sc=new Scanner (System.in);
	 System.out.println("Enter Amount");
	 int amt = sc.nextInt();
	 int N500, N100, N50, N20, N10, N5, N2, N1;
	  N500=amt/500;
	  amt=amt%500;
	  
	  N100=amt/100;
	  amt=amt%100;
	  
	  N50=amt/50;
	  amt=amt%50;
	  
	  N20=amt/20;
	  amt=amt%20;
	  
	   N10=amt/10;
	   amt=amt%10;
	   
	   N5=amt/5;
	   amt=amt%5;
	   
	   N2=amt/2;
	   amt=amt%2;
	   
	   N1=amt/1;
	   amt=amt%1;
	 System.out.println("500 =" +N500);
	  System.out.println("100 =" +N100);
	  System.out.println("50 =" +N50);
	  System.out.println("20 =" +N20);
	  System.out.println("10 =" +N10);
	  System.out.println("5 =" +N5);
	  System.out.println("2 =" +N2);
	  System.out.println("1 =" +N1);
	 
	 
   }
}
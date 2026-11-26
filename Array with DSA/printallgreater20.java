/*Question 20: Write a Java program to print all elements from an integer array that are greater than a given number.
Input:
Array = [10, 25, 5, 40, 18]
Given Number = 20

Output:
Elements greater than 20: 25 40

Explanation:
Traverse the array and compare each element with the given number; if the element is greater than the number, print it.*/
import java.util.Scanner;
class printallgreater20
{
  public static void main (String[]args)
  {
    Scanner sc=new Scanner (System.in);
	System.out.println("Enter array size");
	int n=sc.nextInt();
	int a[]=new int[n];
	System.out.println("Enter array element");
	for(int i=0; i<a.length; i++)
		{
          a[i] = sc.nextInt();
		}
		System.out.print("Enter number to find = ");
		int ele = sc.nextInt();
	 for(int i = 0; i < a.length; i++)
    
	{
		if(a[i]>ele){
			
			System.out.print( "Element greater than "+ ele+": "+ a[i]+ "  ");
		}
	}
	
	
  }
}
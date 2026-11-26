/*Question 17: Write a Java program to count the number of even and odd elements present in a given integer array.
Input :- Array = { 10, 15, 20, 25, 30 }
Output :- Even count = 3
Odd count = 2 Explanation
? An even number is a number that is completely divisible by 2.
? An odd number is a number that is not divisible by 2.
? Traverse the array using a loop.*/
import java.util.Scanner;
class countevenodd
{
  public static void main(String x[])
  {
    Scanner sc=new Scanner (System.in);
	System.out.println("Enter array Size");
	int n=sc.nextInt();
	int a[]=new int[n];
	int Evencount =0;
	int Oddcount =0;
	System.out.println("Enter array element"); 
	for(int i=0; i< a.length; i++)
	{
	   a[i]=sc.nextInt();	
	}
	for(int i=0; i<a.length; i++){
	 if(a[i] % 2 == 0)
	 {
	 Evencount++;	
	}
	}
	for(int i=0; i<a.length; i++){
	 if(a[i] % 2 != 0)
	 {
	 Oddcount++;	
	}
	}
	System.out.println("even count = " + Evencount);
	System.out.println("odd count = " + Oddcount);
  }
}
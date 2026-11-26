/*Question 22: Write a Java program to check whether two integer arrays are equal.
Two arrays are considered equal if:
Input:
Array1 = [10, 20, 30, 40]
Array2 = [10, 20, 30, 40]

Output:
Arrays are equal.

Explanation:
First compare the lengths of both arrays and if they are equal then compare elements at each index; 
if all elements match the arrays are equal otherwise they are not*/
import java.util.Scanner;
class twointegerareequal22
{
public static void main (String[]args)
{
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter Array Size");
  int n=sc.nextInt();
  int a[]=new int[n];
   int b[]=new int[n];
 
  	System.out.println("Enter array1 element");
	for(int i=0; i<a.length; i++)
	{
		a[i]=sc.nextInt();
	} 
	System.out.println("Enter array2 element");
	for(int i=0; i<a.length; i++)
	{
		b[i]=sc.nextInt();
	}
	for(int i=0; i<a.length; i++){
	if(a[i]==b[i]){
		
		System.out.println("Arrays  are equal");
		break;
	}
	else{
		System.out.println("Arrays are Not equal");
		break;
	}
	}
	
	
	
}

}
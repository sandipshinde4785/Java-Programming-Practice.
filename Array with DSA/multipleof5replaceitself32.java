/*Question 32: Replace all elements in the array that are multiples of 5 with the number 5 itself.
Input:
Array = [10, 12, 15, 17, 20]

Output:
Array = [5, 12, 5, 17, 5]

Explanation:
Traverse the array and check each element; if an element is divisible by 5 replace it with 5 otherwise keep the element unchanged.
*/
import java.util.Scanner;
class multipleof5replaceitself32
{
  public static void main (String args[])
  {
	  Scanner sc =new Scanner(System.in);
	  int a[]=new int[5];
	  System.out.println("Enter array value");
	  for(int i=0; i<a.length; i++)
	  {
		  a[i]=sc.nextInt();
	  }
	  for(int i=0; i<a.length; i++)
	  {
		  if(a[i]%5==0)
		  {
			  a[i]=5;
		  }
	  }
	  System.out.println("After replacing itself");
	  for(int i=0; i<a.length; i++)
	  {
		System.out.println(a[i]+"");  
	  }
	  
  }
}
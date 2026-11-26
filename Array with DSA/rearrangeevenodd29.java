/*Question 29: Rearrange the array so that even and odd numbers alternate. Assume the number of even and odd elements is equal.
Input:
Array = [1, 2, 3, 4, 5, 6]

Output:
Array = [2, 1, 4, 3, 6, 5]

Explanation:
Place an even number first followed by an odd number repeatedly until all elements are arranged alternately.
*/
import java.util.Scanner;
class rearrangeevenodd29
{
  public static void main (String x[])
  {
  Scanner sc=new Scanner(System.in);
  int a[]=new int[8];
  System.out.println("Enter array value");
  for(int i=0; i<a.length; i++)
  {
	  a[i]=sc.nextInt();
  }
  int result[]=new int[a.length];
  int evenindex = 0;
  int oddindex = 1;
  for(int i=0; i<a.length; i++)
  {
	 if(a[i]%2==0)
	 {
		result[evenindex]=a[i];  
		evenindex=evenindex+2; 
	 }
    else{
		result[oddindex]=a[i];
		oddindex=oddindex+2;	
	}
   	
  }
  System.out.println("rearrange array");
  for(int i=0; i<a.length; i++)
  {
	System.out.println(result[i]+" "); 
	  
  }
  }
}
/*question 25: Move all zeros in an array to the end while maintaining the relative order of non-zero elements.
Input:
Array = [0, 1, 0, 3, 12]

Output:
Array = [1, 3, 12, 0, 0]

Explanation:
Traverse the array and shift all non-zero elements forward while keeping their order the same, then place all zeros at the remaining
 positions at the end.*/
import java.util.*;
public class MoveZeroAtEnd25
{
   public static void main(String x[])
   {
      int arr[]=new int[5];
	  Scanner xyz = new Scanner(System.in);
	  System.out.println("Enter values in array");
	  for(int i=0; i<arr.length; i++)
	  {
	    arr[i]=xyz.nextInt();
	  }
	  System.out.println("Display original array");
	  for(int i=0; i<arr.length; i++)
	  {
	    System.out.printf("%d\t",arr[i]);
	  }
	  // write move zero logics 
	  for(int i=0; i<arr.length; i++)
	  {
	     for(int j=i; j<(arr.length-1); j++)
		 {
		       if(arr[j]==0)
			   {
			     arr[j]=arr[j+1];
				 arr[j+1]=0;
			   }
		 }
	  }
	  System.out.println("\nDisplay array after moving zero ");
	  for(int i=0; i<arr.length; i++)
	  {
	    System.out.printf("%d\t",arr[i]);
	  }
   }
}
	

 
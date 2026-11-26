/*move zero Number*/

// import java.util.*;
// public class MoveZeroAtEnd
// {
   // public static void main(String x[])
   // {
      // int arr[]=new int[5];
	  // Scanner xyz = new Scanner(System.in);
	  // System.out.println("Enter values in array");
	  // for(int i=0; i<arr.length; i++)
	  // {
	    // arr[i]=xyz.nextInt();
	  // }
	  // System.out.println("Display original array");
	  // for(int i=0; i<arr.length; i++)
	  // {
	    // System.out.printf("%d\t",arr[i]);
	  // }
	  //write move zero logics 
	  // for(int i=0; i<arr.length; i++)
	  // {
	     // for(int j=i; j<(arr.length-1); j++)
		 // {
		       // if(arr[j]==0)
			   // {
			     // arr[j]=arr[j+1];
				 // arr[j+1]=0;
			   // }
		 // }
	  // }
	  // System.out.println("\nDisplay array after moving zero ");
	  // for(int i=0; i<arr.length; i++)
	  // {
	    // System.out.printf("%d\t",arr[i]);
	  // }
   // }
// }







//--------------------------------------------------
import java.util.*;
public class MoveZeroAtEnd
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
	    int j=0;
		for(int i=0; i<arr.length; i++)
		{
			  if(arr[i]!=0)
			  {
				   int temp=arr[i];
				   arr[i]=arr[j];
				   arr[j]=temp;
				   j++;
			  }
		}
	  System.out.println("\nDisplay array after moving zero ");
	  for(int i=0; i<arr.length; i++)
	  {
	    System.out.printf("%d\t",arr[i]);
	  }
   }
}


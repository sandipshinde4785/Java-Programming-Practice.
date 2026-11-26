/*Question 19: Given an integer array, replace all the negative numbers in the array with 0 and print the updated array.
Input:
Array = [5, -3, 7, -1, 0, -6, 4]

Output:
Updated Array = [5, 0, 7, 0, 0, 0, 4]

Explanation:
Traverse the array and check each element; if the element is negative replace it with 0, otherwise keep it unchanged, then print the modified array.*/
// import java.util.Scanner;
// class Replacenegative19
// {
  // public static void main (String []args)
  // {
	// Scanner sc=new Scanner (System.in);
	// System.out.println("Enter size of array");
	// int n=sc.nextInt();
	// int array[]=new int[n];
	// System.out.println("Enter array element");
	// for(int i=0; i<array.length; i++)
	// {
	  // array[i]=sc.nextInt();	
	// }
	// for(int i=0; i<array.length; i++)
	// {
	   // if(array[i]<0){
	   // array[i]=0;
	   // }
	// }
	// System.out.println("Updated Array: " + (array));
	
	
  // }
// }

import java.util.Scanner;

class Replacenegative19
{
  public static void main (String []args)
  {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter size of array");
    int n = sc.nextInt();

    int array[] = new int[n];

    System.out.println("Enter array element");
    for(int i = 0; i < array.length; i++)
    {
      array[i] = sc.nextInt();	
    }

    for(int i = 0; i < array.length; i++)
    {
      if(array[i] < 0){
        array[i] = 0;
      }
    }

    System.out.print("Updated Array: ");
    for(int i = 0; i < array.length; i++) {
      System.out.print(array[i] + " ");
    }
  }
}
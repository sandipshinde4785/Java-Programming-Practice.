/*Question 18: Write a Java program to check whether a given array is empty or not.
Input :- Array elements: { } Explanation
1. Every array has a predefined property called length.
2. If array.length == 0, then the array is empty.
3. Otherwise, the array contains elements.
Output :- Array is empty*/
//import java.util.Scanner;
class ArrayEmptyOrNot18
{
  public static void main (String[] args)
  {
 //  Scanner sc =new Scanner(System.in);
   int a[] ={1};
   //for(int i=0; i<a.length; i++)
   
	  if(a.length == 0) {
		  System.out.println("Array is empty");
	  }
	  else{
		  System.out.println("Array is not empty");
	  }
   
  }
}
/*Question 31: Replace First and Last Element with 0.
Input:
Array = [5, 3, 7, 2]

Output:
Array = [0, 3, 7, 0]

Explanation:
Update the first and last positions of the array with 0 and leave the middle elements unchanged.*/
import java.util.Scanner;
class Firstandlastelement031{
     public static void main (String []args)
	 {
	  Scanner sc = new Scanner(System.in);
	  int a[] = new int[4];
	  System.out.println("Enter array element");
	  for(int i=0; i<a.length; i++)
	  {
		 a[i]=sc.nextInt(); 
	  }
	  a[0]=0;
	  a[a.length-1]=0;
	  System.out.println("element after replace 0");
	  for(int i=0; i<a.length; i++)
	  {
		  System.out.println(a[i]+" ");
	  }
	 }


}
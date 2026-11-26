/*Question 33: Check whether the given array is a palindrome.
Input:
Array = [1, 2, 3, 2, 1]

Output:
true

Explanation:
Compare the first element with the last, the second with the second-last and continue until the middle; if all pairs match the array is a palindrome*/

import java.util.Scanner;
class cheakarraypalindrome33
{
	public static void main(String[]args){
  Scanner sc=new Scanner (System.in);
  int a[]=new int[5];
  System.out.println("enter array value");
  for(int i=0; i<a.length; i++)
  {
	  a[i]=sc.nextInt();
  }
  // int []a={1, 2, 3, 5, 1};
  int start=0;
  int end=a.length-1;
  boolean flag=true;
  while(start<end)
  {
	 if (a[start]!=a[end]){
		 flag=false;
	 }
	 start++;
	 end--;
  }
  if (flag){
	  System.out.println("palindrome");
  }
  else{
	  System.out.println(" not palindrome");
	  
  }
  
  }
  }

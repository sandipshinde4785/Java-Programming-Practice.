/*Q10. Write a Java program to check whether a Vector is empty or not.
Description
● Create a Vector.
● Check using isEmpty() method.
● Print appropriate message.
Input
Enter number of elements:
0
Output
Vector is empty*/
import java.util.*;
class Vector10
{
  public static void main(String[]args){
  Scanner sc=new Scanner (System.in);
  Vector<Integer> v=new Vector<>();
  System.out.println("Enter vector element");
  int n=sc.nextInt();
  for(int i=0; i<n; i++) {
	 v.add(sc.nextInt()); 
  }
 
  if(v.isEmpty()){
	  System.out.println("Vector is empty");  
  }
  else
	  System.out.println("Vector is not empty");
	  
  }
}
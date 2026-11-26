/*Q5. Write a Java program to find the maximum element in a Vector.
Description
● Store integer values.
● Assume first element as max.
● Compare with remaining elements.
● Print maximum value.
Input
Enter elements:
12
45
7
89
34
Output
Maximum element is 89*/
import java.util.*;
class findmaximumelement5{
  public static void main (String[]args)
  {
   Scanner sc=new Scanner(System.in);
   Vector<Integer> v=new Vector<>();
  System.out.println("Enter element");
  //int n=sc.nextInt();
   for(int i=0;i<5;i++)
   {
	   v.add(sc.nextInt());
   }
  int max=v.get(0);
  for(int i=1; i<v.size();i++){
	  if(v.get(i)>max){
		  max=v.get(i);
	  }
  }
  System.out.println("maximum value : "+max);
  }
}
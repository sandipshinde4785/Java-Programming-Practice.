/*Q9. Write a Java program to copy all elements from one Vector into another Vector.
Description
● Create two Vectors.
● Store elements in first Vector.
● Copy using addAll() method.
● Display second Vector.
Input
Enter elements:
5
10
15
20
Output
Second Vector elements:
5
10
15
20*/
import java.util.*;
import java.util.Vector;
class Copyelementonetoanother9{
	public static void main(String[]args){
	  Scanner sc=new Scanner(System.in);
     Vector<Integer> v1 =new Vector<>();
	 Vector<Integer> v2 =new Vector<>();
	 
	 System.out.println("Enter element in vector");
	 for(int i=0; i<5; i++){
		 v1.add(sc.nextInt());
	 }
	 v2.addAll(v1);
	 
	 System.out.println("Second vector element:");
	 for(int num:v2){
		System.out.println(num); 
	 }	
	}
}
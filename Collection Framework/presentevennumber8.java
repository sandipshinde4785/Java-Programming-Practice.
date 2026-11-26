/*Q8. Write a Java program to count how many even numbers are present in a Vector.
Description
● Store integer values.
● Traverse using loop.
● Check number % 2 == 0.
● Count even numbers.
Input
Enter elements:
10
15
20
25
30
Output
Total even numbers = 3
*/
import java.util.Scanner;
import java.util.Vector;
class presentevennumber8{
 public static void main (String[]args){
   Scanner sc=new Scanner(System.in);
   Vector<Integer> v=new Vector<>();
   System.out.println("Enter element in vector");
   for(int i=0; i<5; i++){
	  v.add(sc.nextInt()); 
   }
   int count=0;
   for(int num:v){
   if(num % 2 == 0){
	  count++; 
   }
	   }
	System.out.println("Even number presentin vector= "+count);   
 }
}



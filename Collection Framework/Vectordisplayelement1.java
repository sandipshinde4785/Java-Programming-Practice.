/*Q1.Write a Java program to store 5 integer elements in a Vector and display all elements.
Description
Create a Vector of Integer type.
Accept 5 numbers from user.
Store them using add() method.
Display elements using loop.
Input
Enter 5 numbers:
10
20
30
40
50
Output
Vector elements are:
10
20
30
40
50*/

import java.util.*;
public class Vectordisplayelement1{
 public static void main(String[]args){
 Scanner sc=new Scanner(System.in);
 
   Vector<Integer> v= new Vector<>();
   System.out.println("Enter 5 number");
   for(int i=0; i<5; i++){
     v.add(sc.nextInt());
	 }
	 System.out.println("vector element are:");
	 for(int i = 0; i < v.size(); i++) {
            System.out.println(v.get(i));
        }
}
}

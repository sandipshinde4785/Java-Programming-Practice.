/*Q7. Write a Java program to update an element at a specific position in a Vector.
Description
● Store elements in Vector.
● Ask user for position.
● Accept new value.
● Update using set(index,value) method.
● Display updated Vector.
Input
Enter elements:
10
20
30
40
Enter position to update:
2
Enter new value:
99
Output
Updated Vector:
10
20
99
40*/
import java.util.Scanner;
import java.util.Vector;
class UpdateelementPosition7{
  public static void main(String[]args){
     Scanner sc=new Scanner (System.in);
	 Vector<Integer> v= new Vector<>();
	 System.out.println("Enter vector element");
	 for(int i=0;i<5;i++){
		v.add(sc.nextInt());  
	 }
	 System.out.println("Enter element specific position");
	 int position=sc.nextInt();
	 System.out.println("Enter new value");
	 int value=sc.nextInt();
	 v.set(position, value);
        System.out.println("Updated Vector:");
        for (int i = 0; i < v.size(); i++) {
            System.out.println(v.get(i));
        }	 
  }
}
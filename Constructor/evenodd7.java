/*Question 7: Write a Java program to check whether a number is even or odd using constructor initialization.

Description: Create NumberCheck class with one integer variable. Initialize using constructor and check even or odd using logical condition.
INPUT:
Enter Number: 17

OUTPUT:
17 is Odd Number

EXPLANATION:
Create NumberCheck class with int number field. Use constructor public NumberCheck(int num) to initialize.
 Check if number % 2 == 0 then "Even" else "Odd". Display number and type. Create object new NumberCheck(17) and display result.*/
import java.util.*;
class NumberCheak {
  int num;
  
  NumberCheak(int m){
  num=m;
  }
  void display(){
	  if(num%2==0){
		System.out.println("even"); 
	  }
	  else{
		System.out.println("odd");  
	  }  
  } 
}
public class evenodd7{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("Enter Number");
 int m=sc.nextInt();
 NumberCheak n = new NumberCheak(m);
        n.display();
}
}

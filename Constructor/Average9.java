/*Question 9: Write a Java program to calculate average of three subject marks using constructor.

Description: Create Result class with three subject marks. Initialize using constructor. Calculate average and display result.
INPUT:
Enter Marks: 70 80 90

OUTPUT:
Average Marks: 80

EXPLANATION:
Create Result class with fields mark1, mark2, mark3. Use constructor public Result(int m1, int m2, int m3) to initialize.
 Calculate average as (m1 + m2 + m3) / 3. Create method displayAverage() to print average. Create object new Result(70, 80, 90) and display average.*/
 
import java.util.Scanner;
class Result{
    int marks1;
     int marks2;
     int marks3;
  
   public Result(int m1,int m2,int m3){
    marks1=m1;
	marks2=m2;
	marks3=m3;
	}
	void display(){
		 int average = (marks1 + marks2 + marks3) / 3;
        System.out.println("Average is: " + average);
	
	} 
} 
public class Average9{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("Enter marks m1");
 int m1=sc.nextInt();
  System.out.println("Enter marks m2");
 int m2=sc.nextInt();
  System.out.println("Enter marks m3");
 int m3=sc.nextInt();
 Result r=new Result(m1,m2,m3);
 r.display();
 
}

}

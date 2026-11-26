/*Question 3: Write a Java program to implement Employee Salary Classification.
Create a class Employee with attributes empId, name, and salary.
Determine salary category:
- Salary > 50000 => High Salary
- Salary 20000 to 50000 => Medium Salary
- Salary < 20000 => Low Salary
Input:
Enter Employee Id : 201
Enter Name : Amit
Enter Salary : 45000

Output:
Employee Id : 201
Name : Amit
Salary : 45000
Category : Medium Salary

Explanation:
A class Employee is created with instance variables empId, name, and salary.
An object is created and values are accepted from the user via Scanner.
An if-else ladder is used to classify the salary:
- salary > 50000 prints High Salary
- salary >= 20000 && salary <= 50000 prints Medium Salary
- salary < 20000 prints Low Salary
Since 45000 falls between 20000 and 50000, the category is Medium Salary.
This program teaches multi-condition if-else with class objects.*/

import java.util.Scanner;
class Employee{
 int id;
 String name;
 int salary;
 
 void displayresult()
 {
   if(salary>50000)
   System.out.println("High salary");
    else if(salary>=20000 && salary <=50000)
	System.out.println("Medium salary");
	else if(salary<20000)
	System.out.println("Low salary");
 }
}
public class classify
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
   Employee s = new Employee();
System.out.println("Enter Employee id");
s.id=sc.nextInt();
System.out.println("Enter Employee name");
s.name=sc.next();
System.out.println("Enter Employee salary");
s.salary=sc.nextInt();
s.displayresult();


}
}

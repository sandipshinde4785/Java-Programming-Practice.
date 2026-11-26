/*Question 1: Write a Java program to implement a Student Result System.
Create a class Student with attributes id, name, and marks.
Accept marks from the user and determine whether the student Passes or Fails.
If marks >= 35, print Pass, otherwise print Fail.
Input:
Enter Student Id : 101
Enter Student Name : Rahul
Enter Marks : 72

Output:
Student Id : 101
Student Name : Rahul
Marks : 72
Result : Pass

Explanation:
A class Student is created with three instance variables: id, name, and marks.
An object of the Student class is created in main() using: Student s = new Student();
The user inputs id, name, and marks using Scanner.
An if-else condition checks whether marks >= 35.
Since 72 >= 35, the result is Pass.
If the marks were less than 35, the result would be Fail.
This program teaches class creation, object instantiation, and conditional logic in Java.*/
import java.util.Scanner;

class Student {

    int id;
    String name;
    int marks;
}

public class marks {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student s = new Student();
        System.out.println("Enter Student Id");
        s.id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student Name");
        s.name = sc.nextLine();
        System.out.println("Enter Student Marks");
        s.marks = sc.nextInt();

        if (s.marks >= 35) {
            System.out.println("Result : Pass");
        } else {
            System.out.println("Result : Fail");
        }

        System.out.println("Student Id : " + s.id);
        System.out.println("Student Name : " + s.name);
        System.out.println("Marks : " + s.marks);

       
    }
}
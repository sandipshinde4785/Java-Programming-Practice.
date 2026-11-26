// 1. Write a Java program to demonstrate Encapsulation by creating a Student class with private data
// members name and age, and public getter and setter methods.
import java.util.Scanner;
class Student{
   private String name;
   private int age;
   
   
   public void setname(String name){
       this.name=name;
   }
   
   public String getname(){
     return name;
   }
   
   public void setage(int age){
      this.age=age;
   }
   public int getage(){
	   return age;
   }
}
 
class Encapsulation
{
   public static void main(String[]args){
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter the name");
     String name=sc.next();
     System.out.println("Enter the age");
      int age=sc.nextInt();
      
	  Student s=new Student();
       s.setname(name);
       s.setage(age);	   
   }
}
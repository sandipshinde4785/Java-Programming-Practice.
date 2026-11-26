//Write a Java program to demonstrate Encapsulation by creating an Employee class with:
/*
Enter Employee ID:
101
Enter Employee Name:
Rahul
Enter Employee Salary:
50000

Employee ID: 101
Employee Name: Rahul
Employee Salary: 50000*/

import java.util.*;
class Emp{
	 private int EmployeeID;
	 private String Employeename;
	 private double EmployeeSalary;
	 
	 public void setID(int EmployeeID){
	    this.EmployeeID=EmployeeID;
		}
	  public int getID(){
	    return EmployeeID;
	  }
     
	 public void setname(String Employeename){
	     this.Employeename=Employeename;
	 }
	 public  String getname(){
	    return Employeename;
	 }
	 
	 public void setsalary(double EmployeeSalary){
	      this.EmployeeSalary=EmployeeSalary;
	 }  
	 public double getsalary(){
		 return EmployeeSalary;
	 }
}
class Employee{
   public static void main(String []args){
       Scanner sc=new Scanner(System.in);
	 Emp e=new Emp();
     System.out.println("Enter the EmployeeID");
      int EmployeeID=sc.nextInt();
	 System.out.println("Enter the Employeename");
     String Employeename=sc.next();
	 
	 System.out.println("Enter the employeeSalary");
	  //sc.nextDouble();
	  e.setsalary(sc.nextDouble());
	  
	
	  
	  e.setID(EmployeeID);
	  e.setname(Employeename);
	  //e.setsalary(EmployeeSalary);
	  
	  System.out.println(""+e.getID());
	  System.out.println(""+e.getname());
	  System.out.println(""+e.getsalary());
	  
   }
}
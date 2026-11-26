/* Sort Employees Using Comparable
Create an Employee class with:
id
name
salary
Implement Comparable<Employee> and sort employees based on salary in ascending order
*/
import java.util.*;

  class Employee implements Comparable<Employee>{
    int id;
	String Name;
	double salary;
	
	 Employee(int id, String Name, double salary){
	     this.id=id;
		 this.Name=Name;
		 this.salary=salary;
	 }
	 @Override
	 public int compareTo(Employee e){
		 return Double.compare(this.salary, e.salary);
	 }
	 @Override
	 public String toString(){
		 return id+"  "+Name+"  "+salary;
	 }      
  }	
class Comparable1{
    public static void main (String[]args){
	 ArrayList<Employee> employees =new ArrayList<>();
	 employees.add(new Employee(101, "Rahul", 50000));
	 employees.add(new Employee(102, "Sandip", 40000));
	 employees.add(new Employee(103, "Amey", 55000));
	 employees.add(new Employee(104, "Anil", 30000));
	 
	 Collections.sort(employees);
	  for(Employee e: employees){
		  System.out.println(e);
	  }
	  
	}   
}
/*Q11. Create a POJO class Student with fields:
● id
● name
● marks
Store 5 students in a Vector and display students who scored more than 60 marks.
Description
Program should:
● Create Student class with getters/setters
● Store objects in Vector
● Apply condition marks > 60
● Display qualified students
Input
101 Rahul 55
102 Amit 78
103 Neha 88
104 Pooja 45
105 Kiran 67
Output
Students scoring above 60:
102 Amit 78
103 Neha 88
105 Kiran 67*/
import java.util.*;
class Student{
	private int id;
	private String name;
	private int marks;
	
  public int getid(){
	return id;
}
public String getName(){
	return name;
}
public int getMarks 
	return marks;
}
public void setId(int id){
	this.id=id;
}
public void setName(String name){
	this.name=name;
}
public void setMarks(int marks){
	this.marks=marks;
}
}
public class Vector11
{
 public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
	Vector<Student> v=new Vector<>();
   System.out.println("Enter vector element");
   int n=sc.nextInt();
     
    for(int i=0;i<5; i++){
		Student s=new Student();
		s.setId(sc.nextInt());
		s.setName(sc.next());
		s.setMarks(sc.nextInt());
		v.add(s); 
	}	
	 System.out.println("Students scoring above 60:");
        for (Student s : v) {
            if (s.getMarks() > 60) {
                System.out.println(s.getid() + " " + s.getName() + " " + s.getMarks());
            }
        }
 }
}
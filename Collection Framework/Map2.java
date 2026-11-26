/*Q2. Search Student Marks
Question
Create a Map containing student names and marks. Accept a student name and display the marks if the student exists.
Explanation
Use containsKey() or get() to search for a particular student.
Input
Map:
Rahul = 85
Amit = 72
Priya = 91

Search: Priya
*/
import java.util.HashMap	;
import java.util.Map;
class Map2{
  public static void main(String[]args)
{
  Map<String, Integer> map=new HashMap<>();
  map.put("Rahul",58);
  map.put("Amit",85);
  map.put("Rahul",95);
  String search ="Rahul";
  if(map.containsKey(search)){
	  System.out.println("Marks ="+ map.get(search));
  }
  else{
	  System.out.println("Student not found");
  }
}}
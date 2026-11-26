// import java.util.*;
// public class size {
// public static void main (String[]args)
// {
// ArrayList<String> c=new ArrayList<>();
// c.add("java");
// c.add("python");
// c.add("c");
// c.add("html");
// int len=c.size();
// System.out.println("size ="+len);
// }
// }


import java.util.*;
public class size{
 public static void main (String[]args)
 {
   ArrayList<Integer> c=new ArrayList<>();
   c.add(10,20);
   System.out.println(c.size());
   c.add(20);
   System.out.println(c.size());
   c.add(30);
   System.out.println(c.size());
   int len=c.size();
   System.out.println("size ="+len); 
 } 	
}

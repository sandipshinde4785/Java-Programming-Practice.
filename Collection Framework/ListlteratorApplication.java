import java.util.*;
public class ListlteratorApplication{
public static void main (String []args){
     Vector v= new Vector();
	 v.add(10);
	 v.add(20);
	 v.add(30);
	 v.add(40);
	 Listiterator li =v.listiterator(0);
	 System.out.println("Data travelling using a forward direction");
	 while(li.hasNext()){
	   Object ele=li.next();
	   System.out.println(ele);
	 }
	 li=v.listlterator(v.size());
	 while(li.hasprevious =li.previous();
	 Object previous =li.previous();
	 System.out.println("previous");
	 	 
}
}
   
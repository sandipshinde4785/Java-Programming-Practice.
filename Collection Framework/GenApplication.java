import java.util.*;
public class GenApplication{
       public static void main (String[]args){
           List<Integer> list=new ArrayList<Integer>();
            list.add(5);
			list.add(2);
			list.add(3);
			list.add(1);
			list.add(4);
			System.out.println("Collection without sorting");
			for(Object obj:list){
				System.out.print(obj+"\t");
			}
			   Object objMax=Collections.max(list);
			   Object objMin=Collections.min(list);
			   System.out.println("\nMax value is"+objMax);
			   System.out.println("\nMin value is"+objMin);
			   
			   
             Collections.sort(list);
	         System.out.println("\nCollection with sorting");
	         for(Object obj:list) {
	    	 System.out.print(obj+"\t");
	     }
   Collections.reverse(list);
    System.out.println("\nCollection with reverse");
    for(Object obj:list) {
	 System.out.print(obj+"\t");
	  }
							   
}
}

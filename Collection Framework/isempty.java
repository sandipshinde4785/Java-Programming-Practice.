import java.util.*;

public class isempty{
	 public static void main(String[]args){
		 
	  ArrayList<Integer> al =new ArrayList<>();
	  
	  al.add(10);
	  al.add(20);
	  al.add(30);
	 
	  boolean result  =al.isEmpty();
	 
	 if(result){
	    System.out.println("collection id empty");	 
	 }
	 else{
		 System.out.println("Collection is not empty");
	 }
	 
	}
}
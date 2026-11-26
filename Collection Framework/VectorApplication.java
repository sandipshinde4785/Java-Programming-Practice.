
import java.util.*;
public class VectorApplication {

	public static void main(String[] args) {
		 Vector<Integer>v=new Vector<>();
		 System.out.println("Initial capacity of Vector "+v.capacity());
		 v.add(10);
		 v.add(20);
		 v.add(30);
		 v.add(40);
		 v.add(10);
		 v.add(20);
		 v.add(30);
		 v.add(40);
		 v.add(10);
		 v.add(20);
		 v.add(30);
		 v.add(40);
		 System.out.println("size of vector is  "+v.size());
		 System.out.println("After capacity increment "+v.capacity());
	}
}

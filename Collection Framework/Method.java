// import java.util.*;

// public class Method{
  // public static void main (String[]args){
   
   // ArrayList<Integer> c=new ArrayList<>();
   
   // c.add(10);
   // c.add(20);
   // c.add(30);
   
    // Iterator<Integer> it = c.iterator();
        // while (it.hasNext()) {
            // System.out.println(it.next());
        // }
    // }
// }

// import java.util.*;

// public class Method {
    // public static void main(String[] args) {

       // ArrayList<String> list = new ArrayList<>();

       // list.add("Apple");
        // list.add("Banana");
        // list.add("Mango");
		
        // list.forEach(item ->System.out.println(item));
    // }
// }



import java.util.*;

public class Method {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        Spliterator<Integer> sp = list.spliterator();

        sp.forEachRemaining(System.out::println);
    }
}
   
  
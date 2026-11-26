//create a list of integer and use the stream apl  to filter all even number from list
//requirement : use filter() , identify numbers divisible by 2,, collect the result into a new list

import java.util.*;
import java.util.stream.*;
  
 public class Evennumber{
public static void main (String x[]) {
	  List<Integer> list = Arrays.asList(10, 15, 20, 25, 30, 35, 40);

        List<Integer> evenList = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList()); 
        System.out.println("Original List: " + list);
        System.out.println("Even Numbers: " + evenList);
}
 }  
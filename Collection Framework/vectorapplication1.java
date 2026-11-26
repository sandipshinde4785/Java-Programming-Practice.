import java.util.*;
class vectorApplication{
      public static void main (String []args){
         Vector<Integer> v=new Vector<>();
         v.add(10);
         v.add(20);
         v.add(30);
         v.add(40);
     Iterator i=v.iterator();
     while(i.hasNext()){
            Object obj=i.next();
            System.out.println(obj);		
        }
    }
}
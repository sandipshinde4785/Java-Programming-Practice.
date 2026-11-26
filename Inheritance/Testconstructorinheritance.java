class A{
 A(int x){
   System.out.println("parent constructor"+x);
 }
}
class B extends A{
   B()
   {super(10);	
   System.out.println("child constructor");
}}
public class Testconstructorinheritance
{
public static void main(String x[])
 {
   B b=new B();
 }
}
class A 
{
	 void show(){
		 System.out.println("I am parent show method");
	}
}
class B extends A 
{
	void show(){
		
      System.out.println("I am child method");
	 
	}		
}
public class FCAPP
{
   public static void main(String x[])
   {  B b1 = new B();
       b1.show();
   }
}

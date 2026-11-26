import java.util.*;
class Value
{  int a,b;
   void setValue(int x,int y)
   {  a=x;
      b=y;
   }
}
class Add extends Value 
{
   int getAdd()
   { return a+b;
   }
}
class Mul extends Value 
{   int getMul()
    { return a*b;
	}
}
class Div extends Value 
{
   int getDiv()
   { return a/b;
   }
   
}
class Sub extends Value 
{ int getSub()
  { return a-b;
  }
}
public class CalcApp
{
   public static void main(String x[])
   { 
     Scanner xyz  = new Scanner(System.in);
	  
	    System.out.println("1:ADD");
		System.out.println("2:MUL");
		System.out.println("3:DIV");
		System.out.println("4:SUB");
		
		System.out.println("Enter your choice");
	    int choice=xyz.nextInt();
		System.out.println("Enter two values");
		int a=xyz.nextInt();
		int b=xyz.nextInt();
		switch(choice)
		{
		   case 1:
		   Add ad = new Add();  //object
		     ad.setValue(a,b);    //store value
		   int result=ad.getAdd(); //call
		   System.out.println("Addition is "+result);  
		   break;
		   case 2:
		   Mul m =new Mul();
		    m.setValue(a,b);
			result=m.getMul();
			System.out.println("Multiplication is "+result);
		   break;
		   case 3:
		   Div d= new Div();
		   d.setValue(a,b);
		   result=d.getDiv();
		   System.out.println("Division is "+result);
		   break;
		   case 4:
		   Sub s=new Sub();
		   s.setValue(a,b);
		   result=s.getSub();
		   break;
		   default:
		     System.out.println("Wrong choice");
		}
       
   }
}

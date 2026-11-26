import java.util.*;
class Value
{  int a,b;
   void setValue(int x,int y)
   { a=x;
     b=y;
   }
   int getResult()
   { return 0;
   }
}
class Add extends Value 
{
    int getResult()
	{ return a+b;
	}
}
class Mul extends Value 
{int getResult()
	{ return a*b;
	}
}
class Div extends Value 
{int getResult()
	{ return a/b;
	}
}
class Sub extends Value 
{int getResult()
	{ return a-b;
	}
}
public class DynamicPolyApp
{  public static void main(String x[])
   { Value v1=null;
     do{
	  Scanner xyz = new Scanner(System.in);
	  System.out.println("1:Addition");
	  System.out.println("2:Multiplication");
	  System.out.println("3:Division");
	  System.out.println("4:Substraction");
	  System.out.println("Enter your choice");
	  int choice=xyz.nextInt();
	  System.out.println("Enter two values");
	  int a=xyz.nextInt();
	  int b=xyz.nextInt();
	 switch(choice)
	 {
	    case 1:
		 v1=new Add();
		 v1.setValue(a,b);
		 int r=v1.getResult();
		System.out.println("Addition is "+r);
		break;
		case 2:
		 v1=new Mul();
		 v1.setValue(a,b);
		 r=v1.getResult();
		break;
		case 3:
		 v1=new Div();
		 v1.setValue(a,b);
		 r=v1.getResult();
		 System.out.println("Division is "+r);
		break;
		case 4:
		 v1=new Sub();
		 v1.setValue(a,b);
		 r=v1.getResult();
		System.out.println("Substraction is "+r);
		break;
	 
		default:
		  System.out.println("Wrong choice");
	    }
	 }while(choice!=5);
   }
}

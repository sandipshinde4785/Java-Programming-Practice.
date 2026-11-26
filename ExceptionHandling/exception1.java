import java.util.*;
public class exception1{
  public static void main(String[]args){
         Scanner sc=new Scanner(System.in);
		 System.out.println("Enter First Number");
		 int a=sc.nextInt();
		 System.out.println("Enter Second Number");
		 int b=sc.nextInt();
	  try{
		 int Result=a/b;
           System.out.println("Result"+Result);		 
	  }
	  catch(ArithmeticException e){
		  System.out.println("Cannot divide by zero");
  }
    finally {
            System.out.println("Finally block executed");
        }
	  System.out.println("Program continue");   
  }
}
	  
  
/*
Example: WAP to input basic salary of employee and calculate its total salary using a following terms 
Bs =1000
da=30%
hra=30%
Total =1600   //1000+300+300  bs+da+hra 

*/
import java.util.*;
    public class Totalsalary
{
   public static void main (String x[])
   {
     Scanner xyz = new Scanner(System.in);
	 System.out.println("Enter basic salary");
	 int bs = xyz.nextInt();
	 int da = (bs*30)/100;
	 int hra = (bs*30)/100;
	 int total = bs+da+hra;
	 System.out.println("total salary is " + total);
   }
}	
	
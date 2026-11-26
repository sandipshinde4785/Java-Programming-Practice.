class Loan
{ int mt;
  void setMaxTenure()
  { mt=0;
  }
} 
class Home extends Loan 
{  void setMaxTenure()
   { mt=30;
   }
   int getMaxHomeLoanTenure(){
     return mt;
   } 
}
class Car extends Loan 
{ void setMaxTenure()
   { mt=7;
   }
   int getMaxCarLoanTenure()
   {  return mt;
   }
   
}
class Personal extends Loan 
{ void setMaxTenure()
   { mt=3;
   }
   int getMaxPersonalTenure()
   {  return mt;
   }
}
public class LoanApplication
{
   public static void main(String x[])
   {
       Home h = new Home();
	   h.setMaxTenure();
	   int result =h.getMaxHomeLoanTenure();
	   System.out.println("Home Loan Max Tenure is  "+result);
	   
	   Car c = new Car();
	   c.setMaxTenure();
	   result=c.getMaxCarLoanTenure();
	   System.out.println("Max Car Loan Tenure is "+result);
	   
	   Personal p = new Personal();
	   p.setMaxTenure();
	   result=p.getMaxPersonalTenure();
	   System.out.println("Max Personal Loan Tenure is "+result);
	   
   }
}

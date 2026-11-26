/*Question 10: Write a Java program to create a BankAccount class and check minimum balance condition.

Description: Create BankAccount class with accountNumber, customerName and balance. Initialize using constructor. 
If balance < 1000 display Minimum Balance Warning otherwise Valid Balance.
INPUT:
Enter Account Number: 12345
Enter Customer Name: Suresh
Enter Balance: 800

OUTPUT:
Customer Name: Suresh
Status: Minimum Balance Warning

EXPLANATION:
Create BankAccount with fields accountNumber, customerName, balance.
Use constructor to initialize. Check if balance < 1000 then print "Minimum Balance Warning" else "Valid Balance". Display customer name and status.*/
import java.util.Scanner;
class BankAccount{
 private int accountNumber;
  private String cusName;
  private int balance;
  
  public BankAccount(int accountNumber, String cusName,int balance){
     this.accountNumber=accountNumber;
     this.cusName=cusName;
      this.balance=balance;
   
  }
  
  
  
 public void display(){
	
	System.out.println("Customer name :"+cusName);
	
	 if(balance<1000){
		System.out.println("Minimum Balance Warning");
	 }
	 else{
	  System.out.println("Valid balance");	 
	 }
		
 }  
}
public class Checkbalance10{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("Account Number");
 int Number=sc.nextInt();
  sc.nextLine();
 System.out.println("Customer Name");
 String Name=sc.next();

 System.out.println("balance");
  int balance=sc.nextInt();
  
	BankAccount b=new BankAccount(Number,Name,balance);
	b.display();
	
}
}
/*Question 8: Write a Java program to implement a Bank Balance Checker.
Create a class BankAccount with attributes accountNumber, name, and balance.
Check account status:
- balance >= 10000 => Premium Account
- balance 5000 to 9999 => Normal Account
- balance < 5000 => Low Balance Warning
Input:
Enter Account Number : 98765
Enter Name : Neha
Enter Balance : 4500

Output:
Account Number : 98765
Name : Neha
Balance : 4500
Status : Low Balance Warning

Explanation:
A class BankAccount is created with accountNumber, name, and balance.
The user inputs all three values via Scanner.
An if-else ladder determines the account status:
- balance >= 10000 => Premium Account
- balance >= 5000 && balance <= 9999 => Normal Account
- balance < 5000 => Low Balance Warning
Since 4500 < 5000, the status is Low Balance Warning.
This program models a real-world banking classification using class objects.

Asked In Companies:*/
import java.util.Scanner;
class Bankbalance{
 int accountnumber;
 String name;
 int balance;
 void displayresult(){
  if (balance>=10000)
  System.out.println("premium account");
  else if(balance>=5000 && balance<=9999)
  System.out.println("normal account");
  else if(balance<5000)
  System.out.println("low balance warning");
 
 }
}
public class bankbalancecheaker{
  public static void main (String[]args)
  {
  Scanner sc=new Scanner(System.in);
   Bankbalance t=new  Bankbalance();
  System.out.println("account number");
  t.accountnumber=sc.nextInt();
  System.out.println("name");
  t.name=sc.next();
  System.out.println("balance");
  t.balance=sc.nextInt();
  t.displayresult();
  }
}


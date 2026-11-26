/*Question 10: Write a Java program to create a BankAccount class and check minimum balance condition.

Description: Create BankAccount class with accountNumber, customerName and balance. Initialize using constructor. If balance < 1000 display Minimum Balance Warning otherwise Valid Balance.
Asked In Practice Assignment
INPUT:
Enter Account Number: 12345
Enter Customer Name: Suresh
Enter Balance: 800

OUTPUT:
Customer Name: Suresh
Status: Minimum Balance Warning

EXPLANATION:
Create BankAccount with fields accountNumber, customerName, balance. Use constructor to initialize.
 Check if balance < 1000 then print "Minimum Balance Warning" else "Valid Balance". Display customer name and status.*/
 import java.util.Scanner;
 class BankAccount
 {
   private String AccountNumber; 
   private String customerName;
   private double balance;
   
     BankAccount(String AccountNumber, String customerName, double balance){
	 this.AccountNumber=AccountNumber;
	 this.customerName=customerName;
	 this.balance=balance;
	 }
	  
    public String checkBalance() {
        if (balance < 1000) {
            return "Minimum Balance Warning";
        } else {
            return "Valid Balance";
        }
    }

    public String getCustomerName() {
        return customerName;
    } 
 }
 public class Account {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String AccountNumber = scanner.nextLine();

        System.out.print("Enter Customer Name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter Balance: ");
        double balance = scanner.nextDouble();       
        BankAccount account = new BankAccount(AccountNumber, customerName, balance);
        String status = account.checkBalance();
        System.out.println("Customer Name: " + account.getCustomerName());
        System.out.println("Status: " + status);
    }
}
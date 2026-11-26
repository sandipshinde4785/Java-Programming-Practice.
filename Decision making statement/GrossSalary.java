/*Question 14: Write a java program to input the basic salary of an employee and calculate its Gross salary according to the following.
                  Basic Salary <= 10000 : HRA = 20%, DA = 80%
                  Basic Salary <= 20000 : HRA = 25%, DA = 90%
                   Basic Salary > 20000 : HRA = 30%, DA = 95%
Input:
Basic Salary = 15000

Output
Gross Salary = 32250

Explanation:
Since 15000 ? 20000:
HRA = 25% of 15000 = 3750
DA = 90% of 15000 = 13500

Gross Salary = 15000 + 3750 + 13500 = 32250
*/
import java.util.Scanner;

class GrossSalary {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Basic Salary: ");
        int basicSalary = sc.nextInt();
        
        double hra, da, gross;

        if (basicSalary <= 10000) {
            hra = basicSalary * 0.20;
            da = basicSalary * 0.80;
        } 
        else if (basicSalary <= 20000) {
            hra = basicSalary * 0.25;
            da = basicSalary * 0.90;
        } 
        else {
            hra = basicSalary * 0.30;
            da = basicSalary * 0.95;
        }

        gross = basicSalary + hra + da;

        System.out.println("Gross Salary = " + gross);
        
      
    }
}
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	  
 

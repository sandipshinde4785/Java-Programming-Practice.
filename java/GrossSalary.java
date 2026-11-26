/*Question 44: Write a Java program to calculate gross salary based on basic salary conditions.
Input:
Basic Salary = 18000

Output:
Gross Salary = 34650

Explanation:
Gross salary is calculated by adding HRA and DA to the basic salary according to the given salary slab conditions.*/
import java.util.Scanner;

class GrossSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        double hra = (basic <= 10000) ? (0.2 * basic)
                     : (basic <= 20000) ? (0.25 * basic)
                     : (0.3 * basic);

        double da = (basic <= 10000) ? (0.8 * basic)
                    : (basic <= 20000) ? (0.9 * basic)
                    : (0.95 * basic);

        double gross = basic + hra + da;

        System.out.println("Gross Salary = " + gross);

        
    }
}
/*Question 42: Employee salary hike based on performance and years of service:
? Input: Basic salary, Years of service, Performance rating (1–5)
? Logic:
? If rating >= 4 and service > 5 yrs ? 20% hike
? Else if rating >= 3 ? 10%
? Else ? 5%
? Output: New salary.
Input
Basic Salary
Years of Service
Performance Rating (1–5)

Example Input:
Basic Salary = 30000
Years of Service = 6
Rating = 4

Logic
If rating ? 4 and service > 5 years ? 20% hike
Else if rating ? 3 ? 10% hike
Else ? 5% hike*/

import java.util.Scanner;

public class salaryhike {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter Years of Service: ");
        int years = sc.nextInt();

        System.out.print("Enter Performance Rating (1–5): ");
        int rating = sc.nextInt();

        double hike;

        if (rating >= 4 && years > 5) {
            hike = salary * 0.20;
        } else if (rating >= 3) {
            hike = salary * 0.10;
        } else {
            hike = salary * 0.05;
        }

        double newSalary = salary + hike;

        System.out.println("New Salary = " + newSalary);
    }
}
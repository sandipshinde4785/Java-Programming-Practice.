/*Question 44: Calculate fine for library book return:
? Input: Number of days late
? Logic:
? Up to 5 days ? ?2/day
? 6–10 days ? ?3/day
? 11–30 days ? ?5/day
? More than 30 days ? Membership canceled + ?500 fine
? Output: Total fine + membership status.
Input
Days Late = 12

Logic
Up to 5 days ? ?2 per day
6–10 days ? ?3 per day
11–30 days ? ?5 per day
More than 30 days ? ?500 fine + Membership canceled

Output
Total Fine = ?60
Membership Status = Active

Explanation
12 days falls in 11–30 range.
Fine = 12 × 5 = 60*/


import java.util.Scanner;

class library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter number of days late: ");  // Input
        int daysLate = sc.nextInt();

        int fine = 0;
       String status = "Active";

       
        if (daysLate <= 5) {  // Logic
            fine = daysLate * 2;
        } 
        else if (daysLate <= 10) {
            fine = daysLate * 3;
        } 
        else if (daysLate <= 30) {
            fine = daysLate * 5;
        } 
        else {
            fine = 500;
            status = "Membership Canceled";
        }

      
        System.out.println("Total Fine = " + fine);   // Output
        System.out.println("Membership Status = " + status);

       
    }
}
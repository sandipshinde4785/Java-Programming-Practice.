/*Question 6: Write a java program to find the sum of all natural numbers between 1 to n.
Input:

n = 5

Output:

Sum = 15

Explanation:

The program adds numbers from 1 to 5.
1 + 2 + 3 + 4 + 5 = 15.
*/
import java.util.Scanner;
 class naturalnumber
 { 
       public static void main(String[] args) {
        Scanner  sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n =sc.nextInt();
		int i=0;
        int sum = 0;

        System.out.println("The first " + n + " natural numbers are:");
        //   for (int i = 1; i <= n; i++) 
	    
          while(i<=n){
		   sum += i; 
           
			i++;
			 
			
        } System.out.print(" "+sum);
   }
 } 
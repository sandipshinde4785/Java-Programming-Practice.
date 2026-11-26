/*Question 7: Write a Java program to input cost price and selling price of a product and check profit or loss.
Input:
Cost Price = 500
Selling Price = 650

Output:
Profit

Explanation:
If SP > CP ? Profit
If SP < CP ? Loss
*/
import java.util.*;
class profitloss
{
  public static void main (String []args)
   {
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter cost value");
     int cp = sc.nextInt();
     System.out.println("Enter selling value");
     int sp = sc.nextInt();
     if(sp>cp)
     {
      System.out.println("profit");
     }
    else if(sp<cp)
     {
      System.out.println("loss");
     }
 }

}
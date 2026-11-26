/*Question 32: An automobile company manufactures both a two wheeler (TW) and a four wheeler (FW). A company manager wants to make the production of both types of vehicle according to the given data below:
• 1st data, Total number of vehicle (two-wheeler + four-wheeler)=v
• 2nd data, Total number of wheels = W
The task is to find how many two-wheelers as well as four-wheelers need to manufacture as per the given data.
Example :
Input : • 200 -> Value of V
• 540 -> Value of W
Output : • TW =130   FW=70
Explanation: 130+70 = 200 vehicles (70*4)+(130*2)= 540 wheels.
Input:
V = 200
W = 540

Output
TW = 130
FW = 70

Explanation:
Total vehicles = TW + FW
Total wheels = 2×TW + 4×FW

130 + 70 = 200
(130×2) + (70×4) = 260 + 280 = 540
*/

import java.util.Scanner;

class VehicleCount
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter total number of vehicles (V): ");
    int V = sc.nextInt();

    System.out.print("Enter total number of wheels (W): ");
    int W = sc.nextInt();

    // Check validity conditions
    if (W % 2 != 0 || W < 2 * V || W > 4 * V)
    {
      System.out.println("Invalid Input");
    }
    else
    {
      int FW = (W - 2 * V) / 2;
      int TW = V - FW;

      System.out.println("TW = " + TW + "  FW = " + FW);
    }
  }
}
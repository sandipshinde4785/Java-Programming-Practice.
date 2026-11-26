/*Question 41: Classify temperature reading:
? Input: Temperature in Celsius
? Logic:
? <0 ? Freezing
? 0–20 ? Cold
? 21–35 ? Warm
? 35 ? Hot
? Output: Display weather type.
Input:
Temperature = 15°C

Output:
Cold

Explanation:
Temp < 0 ? Freezing
0–20 ? Cold
21–35 ? Warm
35 ? Hot
*/

import java.util.Scanner;
class classifytemp
{
  public static void main (String []args)
  {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter temprature celsius");
	int temp=sc.nextInt();
	if(temp<0)
	{
		System.out.println("Freezing");
	}
	else if(temp>0 && temp<=20)
    {
	  System.out.println("cold");
	 
	}
   else if(temp>=21 && temp<35){
	   System.out.println("warm");
	   
   }	
   else if(temp>35)
   {
	 System.out.println("hot");  
	   
   }
   else if (temp>100)
   {
	   
	   System.out.println("weapon");
   }
   	
	  
	  
  }
	
}

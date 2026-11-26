/*
Question 7: Write a Java program to convert temperature from Fahrenheit to Celsius.
Input:
Fahrenheit = 98

Output:
Celsius = 36.67

Explanation:
The formula used is:
C = (F ? 32) × 5 / 9
Applying the formula gives the Celsius temperature.
*/

class temperature
{
  public static void main(String []args)
   {
        int Fahrenheit = 90;
        double Celsius;

        Celsius = (Fahrenheit - 32) * 5.0 / 9;

        System.out.println("Fahrenheit = " + Fahrenheit);
        System.out.println("Celsius = " + Celsius);
   }	
}
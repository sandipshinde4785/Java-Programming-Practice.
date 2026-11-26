/*
Question 6: Write a Java program to convert length from centimeter into meter and kilometer.'
Input:
Centimeter = 150
Output:
Meter = 1.5
Kilometer = 0.0015
Explanation:
1 meter = 100 centimeters
1 kilometer = 100000 centimeters
The given value is converted using standard unit conversion formulas.
*/


class Length
{
    public static void main(String[] args)
    {
        int Centimeter;
        
        Centimeter = Integer.parseInt(args[0]);

        int Meter = Centimeter / 100;
        int Kilometer = Centimeter / 100000;

        System.out.println("Centimeter = " + Centimeter);
        System.out.println("Meter = " + Meter);
        System.out.println("Kilometer = " + Kilometer);
    }
}
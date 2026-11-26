/*
Question 9: Write a Java program to enter two angles of a triangle and find the third angle.
Input:
Angle1 = 50
Angle2 = 60

Output:
Third Angle = 70

Explanation:
The sum of all angles in a triangle is 180°.
Third Angle = 180 ? (Angle1 + Angle2).

*/
class Triangle
{
   public static void main (String []args)
   {
     int  Angle1;
     int  Angle2;
	 int  Angle3;
    
     Angle1 = Integer.parseInt(args[0]);
     Angle2 = Integer.parseInt(args[1]);
	 Angle3 = 180 - (Angle1+Angle2);
     
     System.out.println("Third Angle = " + Angle3);  
   
    }
}
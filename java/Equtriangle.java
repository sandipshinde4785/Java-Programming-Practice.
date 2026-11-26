/*Question 10: Write a Java program to calculate the area of an equilateral triangle.
Input : Side = 6
Output : Area = 15.59
Explanation : Area is calculated using the formula for equilateral triangles.
*/
class Equtriangle
{
    public static void main(String args[])
    {
        int side;
        double area;

        side = Integer.parseInt(args[0]);

        area = (Math.sqrt(3) / 4) * side * side;

        System.out.printf("Area = %.2f", area);
    }
}
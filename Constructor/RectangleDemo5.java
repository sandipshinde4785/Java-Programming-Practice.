/*Question 5: Write a Java program to create a Rectangle class and calculate area using constructor.

Description: Create Rectangle class with length and width. Initialize values using constructor and calculate area using formula length × width.
INPUT:
Enter Length: 10
Enter Width: 5

OUTPUT:
Area of Rectangle is: 50

EXPLANATION:
Create Rectangle class with fields length and width. Use constructor public Rectangle(int length, int width) to initialize values. 
Calculate area as length * width. Create method to display area. Create object new Rectangle(10, 5) and display area.*/
import java.util.*;

class Rectangle {
    int length;
    int width;

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    void displayArea() {
        int area = length * width;
        System.out.println("Area of Rectangle is: " + area);
    }
}

public class RectangleDemo5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Length: ");
        int length = sc.nextInt();

        System.out.print("Enter Width: ");
        int width = sc.nextInt();

        Rectangle r = new Rectangle(length, width);
        r.displayArea();
    }
}
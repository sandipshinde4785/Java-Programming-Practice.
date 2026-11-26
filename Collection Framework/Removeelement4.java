/*Q4. Write a Java program to remove a specific element from a Vector.
Description
Store elements in Vector.
Take element to remove.
Use remove() method.
Display updated Vector.
Input
Enter elements:
10
20
30
40

Enter element to remove:
30
Output
Updated Vector:
10
20
40
*/
import java.util.Scanner;
import java.util.Vector;
class RemoveElement4 
{
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        Vector<Integer> v = new Vector<Integer>();
        System.out.println("Enter elements:");
        for (int i = 0; i < 4; i++) 
		{
            v.add(sc.nextInt());
        }
        System.out.println("Enter element to remove:");
        int element = sc.nextInt();

        if (v.contains(element)) 
		{
            v.remove(Integer.valueOf(element));
            System.out.println("Updated Vector:");
            for (int i = 0; i < v.size(); i++) 
			{
                System.out.println(v.get(i));
            }
        } else {
            System.out.println("Element not found.");
        }
    }
}
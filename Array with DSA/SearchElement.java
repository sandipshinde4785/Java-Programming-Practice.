/*Question 6: Write a java program to search an element in an array , its element found or not.
Input:
Array = {10, 20, 30, 40, 50}
Element to search = 30
Output : Element 30 found at index 2
Explanation :
We traverse the array and compare each element with the search key. If it matches, print "found" with index; otherwise print "not found".*/
import java.util.Scanner;

class SearchElement
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        boolean found = false;

        for(int i = 0; i < n; i++)
        {
            if(arr[i] == key)
            {
                System.out.println("Element " + key + " found at index " + i);
                found = true;
                break;
            }
        }

        if(found == false)
        {
            System.out.println("Element not found");
        }
    }
}
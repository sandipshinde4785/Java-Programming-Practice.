/*Question 10: Write a program in java to delete an element at desired position from an array.
Input the size of array : 5

Input 5 elements in the array in ascending order :
1 2 3 4 5

Input the position where to delete : 3

Expected Output : The new list is : 1 2 3 5

*/
import java.util.Scanner;

class DeleteElement
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input the size of array: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Input " + n + " elements in the array:");
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.print("Input the position where to delete: ");
        int pos = sc.nextInt();

        for(int i = pos - 1; i < n - 1; i++)
        {
            a[i] = arr[i + 1];
        }

        
        n--;

        System.out.print("The new list is: ");
        for(int i = 0; i < n; i++)
        {
            System.out.print(a[i] + " ");
        }
    }
}
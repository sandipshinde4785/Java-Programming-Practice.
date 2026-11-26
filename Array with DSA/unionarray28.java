/*Question 28: Write a java program to find the union array of two unsorted arrays.
Input:
Array1 = [1, 2, 3]
Array2 = [2, 3, 4, 5]

Output:
Union Array = [1, 2, 3, 4, 5]

Explanation:
Combine both arrays and remove duplicate elements so that each value appears only once.*/
import java.util.Scanner;

class unionarray28 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        // Array 1 size
        System.out.println("Enter Array1 Size");
        int num1 = sc.nextInt();

        int a[] = new int[num1];

        // Array 1 elements
        System.out.println("Enter Array1 Elements");
        for(int i = 0; i < num1; i++)
        {
            a[i] = sc.nextInt();
        }

        // Array 2 size
        System.out.println("Enter Array2 Size");
        int num2 = sc.nextInt();

        int b[] = new int[num2];

        // Array 2 elements
        System.out.println("Enter Array2 Elements");
        for(int i = 0; i < num2; i++)
        {
            b[i] = sc.nextInt();
        }

        // Union Array
        int union[] = new int[num1 + num2];
        int k = 0;

        // Copy first array
        for(int i = 0; i < num1; i++)
        {
            union[k] = a[i];
            k++;
        }

        // Add unique elements from second array
        for(int i = 0; i < num2; i++)
        {
            boolean found = false;

            for(int j = 0; j < k; j++)
            {
                if(b[i] == union[j])
                {
                    found = true;
                    break;
                }
            }

            if(found == false)
            {
                union[k] = b[i];
                k++;
            }
        }

        // Print Union Array
        System.out.println("Union Array:");

        for(int i = 0; i < k; i++)
        {
            System.out.print(union[i] + " ");
        }
    }
}
/*Question 4: Write a Java program to display even & odd index values from an array.
Input:
Array Size = 6
Array Elements = 5 10 15 20 25 30
Output:
Values at Even Index = 5 15 25
Values at Odd Index = 10 20 30
Explanation:
? Index starts from 0.
? Even index positions are 0, 2, 4, ….
? Odd index positions are 1, 3, 5, ….
? We print the values according to their index category.*/
import java.util.Scanner;

class evenoddindex
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.print("Even Values = ");
        for(int i = 0; i < n; i++)
        {
            if(i % 2 == 0)
            {
                System.out.print(a[i] + " ");
            }
        }

        System.out.print("\nOdd Values = ");
        for(int i = 0; i < n; i++)
        {
            if(i % 2 != 0)
            {
                System.out.print(a[i] + " ");
            }
        }
    }
}



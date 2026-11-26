/*Question 5: Write a Java program to count even & odd values from an array.
Input:
Array Size = 7
Array Elements = 12 17 24 39 40 55 70
Output:
Count of Even Values = 4
Count of Odd Values = 3
Explanation:
? Initialize counters: evenCount = 0, oddCount = 0.
? For each element in the array:

? If divisible by 2 ? increase evenCount.
? Otherwise ? increase oddCount.

? Final counts are displayed.*/
import java.util.Scanner;

class evenoddcount
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        int evencount = 0;
		int oddcount = 0;
        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.print("Even Values = ");
        for(int i = 0; i < n; i++)
        {
            if(a[i] % 2 == 0)
            {
                System.out.print(a[i] + " ");
				evencount++;
            }
        }

        System.out.print("\nOdd Values = ");
        for(int i = 0; i < n; i++)
        {
            if(a[i] % 2 != 0)
            {
                System.out.print(a[i] + " ");
				oddcount++;
            }
        }
		System.out.println("\nEven Count = " + evencount);
        System.out.println("Odd Count = " + oddcount);
    }
}
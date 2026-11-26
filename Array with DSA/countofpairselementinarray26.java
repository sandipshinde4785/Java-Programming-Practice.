/*Question 26: Write a java program to count all pairs of elements 
in an array whose sum is equal to a given number.

Input:
Array = [1, 5, 7, -1, 5]
Sum = 6

Output:
Number of Pairs = 3
*/

import java.util.Scanner;

class countofpairselementinarray26
{
    public static void main(String[] args)
    {
        int a[] = new int[5];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value in array");
        
        for(int i = 0; i < a.length; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter sum");
        int sum = sc.nextInt();

        int count = 0;

        // Check all pairs
        for(int i = 0; i < a.length; i++)
        {
            for(int j = i + 1; j < a.length; j++)
            {
                if(a[i] + a[j] == sum)
                {
                    count++;
                }
            }
        }

        System.out.println("Number of Pairs = " + count);
    }
}
/*Question 30: Replace All Elements Divisible by 3 with -1.
Input:
Array = [3, 6, 7, 9, 10]

Output:
Array = [-1, -1, 7, -1, 10]

Explanation:
Traverse the array and if an element is divisible by 3 replace it with -1 while keeping other elements unchanged.*/
import java.util.Scanner;

class replaceelement30
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.println("Enter array values");
        for(int i = 0; i < a.length; i++)
        {
            a[i] = sc.nextInt();
        }
        for(int i = 0; i < a.length; i++)
        {
            if(a[i] % 3 == 0)
            {
                a[i] = -1;
            }
			else{
				a[i]=a[i];
			}
        }
		System.out.println("Updated Array:");

        for(int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " ");
        }
  }
}
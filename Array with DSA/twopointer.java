import java.util.Scanner;
class twopointer
{
  public static void main (String x[])
  {
   int a[]=new int[3];
   Scanner sc=new Scanner(System.in);
   System.out.println("enter value in array");
   for(int i=0; i<a.length; i++)
		{
		   a[i]=sc.nextInt();
		}
   int L=0,R=(a.length-1);
   while(L<R)
   {
	   int temp=a[L];
	   a[L]=a[R];
	   a[R]=temp;
	   L++;
	   R--;
   }
    System.out.println("Reversed Array:");

        for(int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " ");
        }

  }
}
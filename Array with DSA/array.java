import java.util.Scanner;
class array
{
  static int a[];
  public static void main (String x[])
  {
    Scanner xyz=new Scanner(System.in);
	a =new int [5];
	System.out.println("enter array");
	for(int i=0;  i<a.length; i++)
	{
	  a[i]= xyz.nextInt();
	}
	
  }
}
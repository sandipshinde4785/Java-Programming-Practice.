/*Example: WAP to input string and extract digit from string and calculate its sum
String str=”abc123mno456pqr”;
1+2+3+4+5+6 = 21
*/
import java.util.Scanner;
public class stringex2
{
  public static void main(String x[])
 {
    Scanner sc=new Scanner (System.in);
    System.out.println("Enter string");
	String str=sc.nextLine();
	String result="";
	int sum=0;
	for(int i=0; i<str.length(); i++){
		char ch=str.charAt(i);
		if(ch>=48 && ch<=57){
		 sum=sum+((int)ch-48);
		}
		
	}
     System.out.println("Result is   "+sum);
 }
}
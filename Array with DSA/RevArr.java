public class RevArr{
public static void main (String[]args){
 int a[]=new int[]{10,20,30,40,50};
      System.out.println("Display original array");
	  for(int i=0;i<a.length;i++)
	  {
		  System.out.println(a[i]);
	  }
	  int j=0;
	  for(int i=0; i<(a.length); i++)
	  {
		 int temp =a[0];
          for(j=0; j<a.length-i-1;j++)
		  {
			  a[j]=a[j+1];			  
		  }			  
		  a[j]=temp;
	  }
	  System.out.println("Display reverse array");
	  for(int i=0; i<a.length;i++){
		  System.out.println(a[i]);
	  }
}
} 
public class ThreadUsingLambda
{
 public static void main(String x[])
 {
    Runnable r=()->{
      {
		 try{
			 for(int i=1; i<5;i++){
				 System.out.println("i is"+i);
				     Thread.sleep(1000);					 
			 }
		 } 
		 catch(Exception ex){
			 System.out.println("error is"+ex);
		 }
		  
	  }
   };
   Thread t=new Thread(r);
   t.start();
 }
}
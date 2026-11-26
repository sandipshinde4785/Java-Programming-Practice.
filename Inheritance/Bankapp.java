interface Bank{
    void interest();
   
   }
   public class Bankapp{
   public static void main(String[]args)
   {
    Bank b=new Bank(){
	public void interest(){
	@Override
	System.out.println("Interest = 8%");
	
	}
   };
   b.interest();
    
   }
}

// interface Bank {
    // void interest();
// }

// public class BankApp {

    // public static void main(String[] args) {

        // Bank b = new Bank() {

            // @Override
            // public void interest() {
                // System.out.println("Interest = 8%");
            // }
        // };

        // b.interest();
    // }
// }

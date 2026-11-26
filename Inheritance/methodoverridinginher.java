class P
{
   void a(int x)
   { System.out.println("I am parent method"+x);
   }
}
class C extends P 
{
  void show()
  { System.out.println("I am child method");
  }
}
public class methodoverridinginher
{
  public static void main(String x[]){
  C c1=new C();
  P p1=new P();
  c1.show();
  p1.a(10);
  }
}
//2. Write a Java program to demonstrate Inheritance using the extends keyword. Create a Parent class
//with a method display() and a Child class that inherits and calls the method.

class parent {
     void Display(){
	   System.out.println("Hello java");
	 }
}

class child extends parent{

}
class Inheritance {
   public static void main (String []args){
       child c=new child();
	    c.Display();
   }
}


/*
Question 19: Write a Java program that reads a number and displays its cube.
Input:
Number = 4

Output:
Cube = 64

Explanation:
The cube of a number is calculated by multiplying the number by itself three times.
4 × 4 × 4 = 64.
*/ 

class Ncube
{
  public static void main (String args[])
  
  {
    int num, cubs;
	
	num = Integer.parseInt(args[0]);
	
	cubs = num * num * num;
	
	System.out.println("Cubs = " + cubs);

  }
}
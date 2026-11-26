/*Question 4: Write a Java program to handle NullPointerException.

Create a string variable and assign null value. Try to find its length and handle the exception using try-catch block.
Asked In Practice Assignment
Input:
String value: null

Output:
Exception occurred: String value is null

Explanation:
NullPointerException occurs when trying to call methods on null reference. When string variable is assigned null value and length() method is called, 
exception is thrown because there is no actual string object. Use try-catch to handle this and display appropriate error message. 
Always check for null before calling methods on objects.*/
public class Exception4 {
    public static void main(String[] args) {
        String value = null;   

        try {
            int length = value.length();   
            System.out.println("Length of string: " + length);
        } catch (NullPointerException e) {
            System.out.println("Exception occurred: String value is null");
        } finally {
            System.out.println("Null check operation completed.");
        }
    }
}
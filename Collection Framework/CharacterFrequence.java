/*Q3. Count Character Frequency
Question
Write a Java program to count how many times each character occurs in a String using a HashMap.
Explanation
Store each character as a key and its occurrence count as the value.
Input
banana
Output
b = 1
a = 3
n = 2
*/
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;
class CharacterFrequence
{
   public static void main(String[]args){
   Scanner sc=new Scanner(System.in);
   System.out.println("");
   String str=sc.nextLine();
   HashMap<Character,Integer> map=new HashMap<>();
   
   for(int i=0;i<str.length();i++){
	  char ch=str.charAt(i);
	  map.put(ch, map.getOrDefault(ch, 0) + 1);
   }
	  for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            System.out.println(
                entry.getKey() + " = " + entry.getValue()
            );
   }
   }
 }/*
 import java.util.HashMap;
import java.util.Map;

class CharacterFrequence {
    public static void main(String[] args) {

        HashMap<Character, Integer> map = new HashMap<>();

        map.put('b', 1);
        map.put('a', 3);
        map.put('n', 2);

        
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            System.out.println(
                entry.getKey() + " = " + entry.getValue()
            );
        }
    }
}*/
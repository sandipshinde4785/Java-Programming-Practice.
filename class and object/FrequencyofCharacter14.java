/*14. Find Frequency of Character
Class Name: CharacterFrequency
Methods:
void setData(String str, char ch)
int getFrequency()
Description
Count how many times a character appears.
Example
Input:
 "banana", 'a'
Output:
 3*/
 import java.util.Scanner;
 class CharacterFrequency
{
    String str;
    char ch;

    void setData(String str, char ch)
    {
        this.str = str;
        this.ch = ch;
    }

    int getFrequency()
    {
        int count = 0;

        for(int i = 0; i < str.length(); i++)
        {
            if(str.charAt(i) == ch)
            {
                count++;
            }
        }

        return count;
    }
}

public class FrequencyofCharacter14
{
    public static void main(String args[])
    {   Scanner sc=new Scanner(System.in);
	     String str=sc.next();
		  char ch = sc.next().charAt(0);
        CharacterFrequency c = new CharacterFrequency();

        c.setData("Sandip",'a');

        System.out.println(c.getFrequency());
    }
}
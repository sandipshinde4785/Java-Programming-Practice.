/*13. Count Special Characters
Class Name: SpecialCharacterCount
Methods:
void setString(String str)
int getSpecialCharacterCount()
Description
Counts symbols like @,#,$,%,&.
Example
Input: "Java@123#"
Output: 2
*/
class SpecialCharacterCount{
 String str;

    void setString(String str)
    {
        this.str = str;
    }

    int getSpecialCharacterCount()
    {
        int count = 0;

        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);

            if(!Character.isLetterOrDigit(ch) && ch != ' ')
            {
                count++;
            }
        }

        return count;
    }
}

public class CountSpecialCharacters13
{
    public static void main(String args[])
    {
	    Scanner sc=new Scanner(System.in);
		
		String str =sc.nextInt();
        SpecialCharacterCount s = new SpecialCharacterCount();

        s.setString(str);

        System.out.println(s.getSpecialCharacterCount());
    }
}
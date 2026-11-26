/*Example: WAP to create class name as Player with field id,name and run and
 we have create 5 objects of player and sort player data by using id of player */
 
 
import java.util.*;
class player{

private int id;
private String name;
private int run;

public void setid(int id)
{
 this.id=id;
}
public int getid()
{
return id;
}
public void setname(String name)
{
 this.name=name;
}
public String getname()
{
return name;
}
public void setrun(int run){
 this.run=run;
}
public int getrun()
{
 return run;
}
}
public class playerApplacation
{
 public static void main(String x[])
 {
 player p[]=new player[5];{
 for(int i=0; i<p.length;i++)
 {
 Scanner xyz=new Scanner(System.in);
 System.out.println("enter name id and run of player");
 String name=xyz.nextLine();
 int id=xyz.nextInt();
 int run=xyz.nextInt();
 p[i]=new Player();
 p[i].setid(id);
 p[i].setname(name);
 p[i].setrun(run);
 }
 System.out.println("display the all player before sorting");
 for(int i=0; i<p.length;i++){
  System.out.println(p[i].getid()+p[i].getname()+p[i].getrun());
 }
 for (int i=0;i<P.length;i++){
   for (int j=(j+1);j<p.length;j++)
   {
     if(p[i].getid()>p[j].getid())
      {
       player temp=p[i];
	   p[i]=p[j];
	   p[j]=temp; 
      }

   }
   
 }
System.out.println("display the all player after sorting");
		for(int i=0; i<p.length; i++)
		{ 
		   System.out.println(p[i].getId()+"\t"+p[i].getName()+"\t"+p[i].getRun());
		}
 }
}}

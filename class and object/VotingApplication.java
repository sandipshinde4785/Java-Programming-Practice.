import java.util.*;
class Ward
{
  private int id;
  private String name;
  public void setId(int id)
  { this.id=id;
  }
  public int getId()
  { return id;
  }
  public void setName(String name)
  { this.name=name;
  }
  public String getName(){
   return name;
  }
}
class Voter 
{
	  private int id;
	  private String name;
	  private int age;
	  private Ward ward;
	  private boolean status;
	  private boolean voteStatus;
	  
	  public void setVoteStatus(boolean voteStatus)
	  { this.voteStatus=voteStatus;
	  }
	  public boolean isVoterStatus()
	  {  return voteStatus;
	  }
	  public void setId(int id)
	  { this.id=id;
	  }
	  public int getId()
	  { return id;
	  }
	  public void setName(String name)
	  { this.name=name;
	  }
	  public String getName(){
		   return name;
	  }
	  public void setAge(int age)
	  { this.age=age;
	  }
	  public int getAge(){
		  return age;
	  }
	  public void setWard(Ward ward)
	  { this.ward=ward;
	  }
	  public Ward getWard(){
		  return ward;
	  }
	  public void setStatus(boolean status)
	  { this.status=status;
	  }
	  public boolean isStatus(){
		   return status;
	  }
	  
}
class VotingMachine
{
   private Ward wards[];
   private Voter voterList[];
   public void setWards(Ward wards[])
   { this.wards=wards;
   }
   public void showWards()
   {  System.out.println("ID\tNAME");
      for(int i=0;i<wards.length; i++)
	  { System.out.println(wards[i].getId()+"\t"+wards[i].getName());
	  }
   } 
   public void setVoters(Voter voterList[])
   { this.voterList=voterList;
   }
   public void showVoterListWithoutWard()
   {  boolean flag=true;
      for(int i=0;i<voterList.length; i++)
	  { 
           if(voterList[i].getWard()==null)
		   {  flag=false;
System.out.println(voterList[i].getId()+"\t"+voterList[i].getName()+"\t"+voterList[i].getAge());
		   }
	  }
	  if(flag)
	  { System.out.println("no voter without ward");
	  }
   } //5  - 5 
    public void showVoterListWithWard()
   {   int count=1;
      for(int i=0;i<voterList.length; i++)
	  { 
           if(voterList[i].isStatus())
		   {  ++count;
		    Ward w=voterList[i].getWard();
System.out.println(voterList[i].getId()+"\t"+voterList[i].getName()+"\t"+voterList[i].getAge()+"\t"+w.getName());
		   }
	  }
	  if(count==1)
	  { System.out.println("All voters without ward");
	  }
	  else if(count<voterList.length)
	  {System.out.println("some voters without ward");
	  }
	   
   }
   
   void allocateWardToVoter(){
	  System.out.println("WardID\tWARDNAME\n");
	  for(int i=0; i<wards.length; i++)
	  { 
         System.out.println(wards[i].getId()+"\t"+wards[i].getName());
	  }
	  System.out.println("VID\tVNAME\tVAGE");
	  for(int i=0; i<voterList.length; i++)
	  {
System.out.println(voterList[i].getId()+"\t"+voterList[i].getName()+"\t"+voterList[i].getAge()+"\t"+voterList[i].isStatus());
	  }
	  Scanner xyz  = new Scanner(System.in);
	  //ward allocation logics 
	  System.out.println("Enter Ward id");
	  int wid=xyz.nextInt();
	  System.out.println("Enter  Voter id");
	  int vid=xyz.nextInt();
	  boolean flag=true;
	  Ward ward=wards[0];
	  for(int i=0;i<wards.length;i++)
	  {
		    if(wards[i].getId()==wid)
			{  flag=false;
				ward=wards[i];
			    break;
			}
	  }
	  for(int i=0; i<voterList.length;i++)
	  {     
		  
		    if(voterList[i].getId()==vid && ward.getId()==wid)
		   {  flag=false;
			  Ward w=ward;
			  voterList[i].setWard(w);//
			  voterList[i].setStatus(true);
		   }			   
	  }
	  if(flag)
	  { System.out.println("No ward or voter may be present");
	  }
   }
   void vote(int voterId)
   {
	    for(int i=0; i<voterList.length; i++)
		{
			  if(voterList[i].getId()==voterId && voterList[i].isVoterStatus()==false && voterList[i].isStatus()==true)
			  {
				  voterList[i].setVoteStatus(true);
			  }
		}
   }
   void checkVoterAttendance(){
	   for(int i=0;i<voterList.length;i++)
	   {
		   if(voterList[i].isVoterStatus())
		   {
	   Ward w=voterList[i].getWard();
	System.out.println(voterList[i].getId()+"\t"+voterList[i].getName()+"\t"+w.getName());
		   }
	   }
   }
}
public class VotingApplication
{
    public static void main(String x[])
	{ VotingMachine vm = new VotingMachine();
	   do{
	     Scanner xyz =new Scanner(System.in);
		 System.out.println("1:Add New Wards");
		 System.out.println("2:View Wards");
		 System.out.println("3:Add New Voters");
		 System.out.println("4:Show voter without ward");
		 System.out.println("5:Show Voter with ward");
		 System.out.println("6:Allocate ward to Voters");
		 System.out.println("7:Vote");
		 System.out.println("8:Check voter attendance");
		 System.out.println("9:Exit");
		 System.out.println("Enter your choice");
		 int choice=xyz.nextInt();
		 xyz.nextLine();
		 switch(choice)
		  {  
		    case 1:
			 Ward w[]=new Ward[2];
			 for(int i=0;i<w.length;i++)
			 { w[i]=new Ward();
			   System.out.println("Enter ward name and id");
			   String wardName=xyz.nextLine();
			   int wardId=xyz.nextInt();
			   w[i].setName(wardName);
			   w[i].setId(wardId); 
			    xyz.nextLine();
			 }
			 vm.setWards(w);//set wards to voting machine 
			break;
			case 2:
			  vm.showWards();
			break;
			case 3:
			 Voter voterList[]=new Voter[5];
			 for(int i=0; i<voterList.length;i++)
			 {
				  voterList[i]=new Voter();
				  System.out.println("Enter voter name id and age");
				  String voterName=xyz.nextLine();
				  int voterId=xyz.nextInt();
				  int voterAge=xyz.nextInt();
				  voterList[i].setId(voterId);
				  voterList[i].setName(voterName);
				  voterList[i].setAge(voterAge);
				  xyz.nextLine();
			 }
			 vm.setVoters(voterList);
			 break;
			 case 4:
			  vm.showVoterListWithoutWard();
			 break;
			 case 5:
			  vm.showVoterListWithWard();
			 break;
			 case 6:
			 vm.allocateWardToVoter();
			 break;
			 case 7:
			 System.out.println("Enter voter id");
			 int voterId=xyz.nextInt();
			 vm.vote(voterId);
			 break;
			 case 8:
			 vm.checkVoterAttendance();
			case 9:
			 System.exit(0);
			break;
			default:
			 System.out.println("Wrong choice");
		 }
	   }while(true);//infinite loop
	}
}

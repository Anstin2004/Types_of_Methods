package Task_for_Types_of_Methods;

class Students{
	String Name;
	int Rollno;
	char Grade;
	Students(){
		this.Name="Ancy";
		this.Rollno=11;
		this.Grade='A';
	}
	Students(String Name, int Rollno, char Grade){
		this.Name=Name;
		this.Rollno=Rollno;
		this.Grade=Grade;
		System.out.println("Hi Your name is '"+Name+"' , roll no is '"+Rollno+"' and the achived grade is '"+Grade+"' \n Thank You");
	}
	Students(Students copy){
		this.Name=copy.Name;
		this.Rollno=copy.Rollno;
		this.Grade=copy.Grade;
		System.out.println("Hi Your name is '"+Name+"' , roll no is '"+Rollno+"' and the achived grade is '"+Grade+"'\nThank You");
	}
}


public class Three_Constructors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students s=new Students();
		Students s1=new Students("Anstin",11,'A');
		Students s2=new Students("Jenil",21,'B');
		Students s3=new Students("Arul",19,'C');
		
		Students s4=new Students(s1);
	}

}

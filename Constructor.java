package Types_of_Methods;
// Default Constructor

class Default_Constructor{
	Default_Constructor(){
		System.out.println("This is my default Constructor");
	}
}



// Parameterised Constructor

class Parameterised_Constructor{
	int empId;
	String empName; // variable in the heap memory
	
	Parameterised_Constructor(int id, String Name){ // Stack memory, constructor with parameter
		
		empId=id; // id is a temp argument
		empName=Name;
	}
}


// Copy Constructor

class EmployeeCopy{
	int emplId;
	String emplName;
	
	EmployeeCopy(int id2, String Name2){
		this.emplId=id2;
		this.emplName=Name2;
	}
	EmployeeCopy(EmployeeCopy copy){
		this.emplId=copy.emplId;
		this.emplName=copy.emplName;
	}
}
public class Constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Constructor is invoked while
		//Creating an object 
		Default_Constructor dc=new Default_Constructor();
		Parameterised_Constructor pc=new Parameterised_Constructor(21,"Anstin");
		System.out.println(pc.empId+ "\n"+pc.empName);
		
		
		EmployeeCopy ec=new EmployeeCopy(11 ,"Jenil");
		System.out.println(ec.emplId); //emplId will be called in Stack memory
		System.out.println(ec.emplName);
	}

}

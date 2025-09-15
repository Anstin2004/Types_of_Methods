package Types_of_Methods;

public class Static_method {
	
	//static return_type function_variable
	static int count;
	static void mystaticMethod() { //Static method
		count++;
		System.out.println("Static method can be called without objects");
	}
	
	public static void main(String[] args) {
		
		mystaticMethod(); //directly calling static method without obj
	}

}

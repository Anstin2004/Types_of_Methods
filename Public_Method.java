package Types_of_Methods;

public class Public_Method {

	//Public return_type function_variable
	public void mypublicMethod() {
		System.out.println("Public method will be used with objects");
	}
	
	public static void main(String[] args) {
		Public_Method obj=new Public_Method();
		obj.mypublicMethod(); // calling with object

	}

}

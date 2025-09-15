package Types_of_Methods;


class Myclass{
	
	private void display(){//private method
		System.out.println("Hello from private method");;
	}
	public void calldisplay() { // Public method
		display();
	}
}
public class Private_Method {

	public static void main(String[]args) {
		Myclass obj=new Myclass();
		obj.calldisplay();
	}
}

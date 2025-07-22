package ExceptionHandling_22;

public class Browser_03 {
	
	public void search() {
		System.out.println("M1 method");
		cart();
	}
	
	public void cart() {
		System.out.println("M2 method");
		try {
			bankPayment();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Arithmetic exception handled");
		}
	}
	
	public void bankPayment() throws ArithmeticException{
		System.out.println("Bank Payment method");
		int i=9/0;
	}
	//throws keyword is used to supply exception from one method to another method (caller method).
//Caller method: we should never add try-catch block in the main method.
	public static void main(String[] args) {
		
		Browser_03 b=new Browser_03();
		b.search();
		
		System.out.println("Bye!");
		
	}

}

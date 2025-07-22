package ExceptionHandling_22;

public class ThrowKeyword_04 {

	public static void main(String[] args) {

		//Throw: your own custom exception: User defined exception
		String data=null;
		
		if(data==null) {
			throw new RuntimeException("DATANOTFOUNDEXCEPTION");
		}
		
		System.out.println("Bye!");//Dead code
		
	}

}

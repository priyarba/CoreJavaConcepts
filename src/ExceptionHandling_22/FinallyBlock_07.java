package ExceptionHandling_22;

public class FinallyBlock_07 {

	public static void main(String[] args) {
		//Finally block will be executed irrespective of exception occurs or not.
		//finally is always defined with try-catch block.
		//Cannot have more than one finally block .
		//cannot have multiple catch blocks when finally block is present.
		
		//try always looks for finally block.
		// try block can have nested try catch blocks.
		System.out.println("A");
		System.out.println("A");
		
		try {
			int i=9/3;
		} 
		catch (ArithmeticException e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("Finally block is executed");
			
		}
		//Use case:
		//1. make the connection with DB: un,pwd, ip:port: try-catch block
		//2. hit the SQL Query : try-catch block
		//3. result from DB : try-catch block
		//4. display the data on UI : try-catch block
		//5. Close connection : finally block
	}

}

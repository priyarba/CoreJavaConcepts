package ExceptionHandling_22;

public class Employee_01 {

	String name;
	public static void main(String[] args) {
		System.out.println("A");
		
		try {
			
			Employee_01 e=new Employee_01();
			e=null;
			e.name="Priya"; // NullPointerException
			
			
			int i=9/0; // ArithmeticException
			System.out.println("Hello");// this line will not be executed if an exception occurs in the try block
		} 
		catch (ArithmeticException e) {
			System.out.println("Arithematic exception handled");
			e.printStackTrace();// prints the exception stack trace
		}
		
		catch (NullPointerException e) {
			System.out.println("Null pointer exception handled");
			e.printStackTrace();// prints the exception stack trace
		}
		
//		catch (Exception e) {
//			System.out.println("Exception handled");
//			e.printStackTrace();// prints the exception stack trace
//		}
		
		//best practice is to have multiple catch blocks for different exceptions
		// should have only 1 try block and can have multiple catch blocks
		//Throwable is the super class for all exceptions in Java
		//Exception is a class of all exceptions; and child of Throwable
		//Object is the super class for all classes in Java
		
		//Error also is the child of Throwable
		//Error is used to indicate serious problems that a reasonable application should not try to catch
        //Errors are not meant to be caught by applications, they are usually thrown by the JVM
		// like OutOfMemoryError, StackOverflowError, etc.
		//Error cannot be used to handle exceptions
		System.out.println("Bye");
	}

}

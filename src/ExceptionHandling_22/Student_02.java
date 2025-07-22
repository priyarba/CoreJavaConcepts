package ExceptionHandling_22;

public class Student_02 {
	
	public void m1() {
		System.out.println("m1");
		m2();
	}
	
	public void m2() {
		System.out.println("m2");
		m1();
	}

	public static void main(String[] args) {
		
		Student_02 s=new Student_02();
		
		try {
			s.m1();
		} catch (StackOverflowError e) {
			System.out.println("StackOverflowError handled");
		}
		
		System.out.println("Bye");
		

	}

}

//-Xss <size> sets the stack size for the thread


//Exceptions are of 2 types: checked and unchecked
//Checked exceptions are checked at compile time, like IOException, SQLException, etc.
//Unchecked exceptions are not checked at compile time, like NullPointerException, ArithmeticException, etc.

//RuntimeException is the parent class for all unchecked exceptions
//1.Arithematic Exception
//2.NullPointerException
//3.ClassCastException
//4.IndexOutOfBoundsException
	//ArrayIndexOutOfBoundsException
	//StringIndexOutOfBoundsException

//Compile time exceptions are checked exceptions
//1. IOException
	//EOFException
	//FileNotFoundException
	//InterruptedIOException

//2. SQLException
//3. AWTException: used in GUI programming
//4. InterruptedException


//Error : 
//1. VirtualMachineError
	//StackOverflowError
	//OutOfMemoryError
//2. AssertionError


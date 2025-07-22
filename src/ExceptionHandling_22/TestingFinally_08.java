package ExceptionHandling_22;

public class TestingFinally_08 {
	
	public static int getMarks(String studentName) {
		System.out.println("getting marks for : " + studentName);
		
		if(studentName.equals("Vibha")) {
			try {
				//int i=9/0;
				int i=9/3;
				
				System.exit(1);//shut down the JVM : program will be terminated immediately
				
				return 30;
				
			} catch (ArithmeticException e) {
				System.out.println("AE is coming");
				return 10;
			}
			
			finally {
				System.out.println("finally block");
				return 80;
				//return 80 will always overide the above return statements
			}
		}
		
		else if(studentName.equals("Monika")) {
			return 90;
		}
		
		else if(studentName.equals("Veena")) {
			return 80;
		}
		
		else {
			System.out.println("No student found..");
			return -1;
		}
	}

	public static void main(String[] args) {
		
		int m1=TestingFinally_08.getMarks("Vibha");
		System.out.println(m1);

	}

}

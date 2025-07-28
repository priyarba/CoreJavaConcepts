package StringManipulation_25;

public class StringBuilderAndStringBuffer {

	public static void main(String[] args) {
		//StringBuilder and StringBuffer cannot create the literals
		//These are not part of String constant pool
		
		//String Builder: was added in 1.5 version
		//Not Thread safe: if number of users can use the object at the same time.(Parallel execution)
		//Hence its not synchronized.
		//It is faster than StringBuffer
		
		
		
		StringBuilder sb=new StringBuilder("testing"); // only 1 object will be created
		sb.append("automation");
		System.out.println(sb);//testingautomation
		
		//after append  the value of the variable is modified, unlike String
		
		
		//String Buffer: was added in 1.0 version
		//It is thread-safe: Multiple users can use the object one after another.(Sequential execution)
		//Hence it is synchronized.
		//It is slower than StringBuilder
		
		
		//StringBuffer sb1=new StringBuffer();
		
		//Reverse a String using StringBuilder
		String str="Selenium";
		StringBuilder sb1=new StringBuilder(str);
		System.out.println(sb1.reverse());
		
	}

}

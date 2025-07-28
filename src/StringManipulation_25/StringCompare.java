package StringManipulation_25;

public class StringCompare {

	public static void main(String[] args) {
		
		
		//1. String Constant pool
		
		//string literals
		String s1="hello selenium";
		
		String s2=new String("hello selenium");
		
		System.out.println(s1==s2);//false
		System.out.println(s1.equals(s2));//true
		
		// == : checks object references
		//equals : compares the value
		
		String s3="hello selenium";
		
		System.out.println(s1==s3);//true
		System.out.println(s1.equals(s3));//true
		System.out.println(s2==s3); //false
		
		String s4="hello Selenium";
		
		String str=new String("testing"); //2 values will be created in memory: 1 in heap; 1 in String constant pool
		String st="testing"; //since it already present in SCP, new value will not be created 
								//and ref will be pointed to the existing string .
		
		//2. Strings are immutable -- value of references cannot be changed
		//if you assign a new value to a variable, it doesnot overwrite old value.
		//instead it breaks connection from old value and points to new value in String constant pool
		String t1="hello";
		t1.concat("Automation");
		System.out.println(t1); //hello
		
		//3. there are 2 mutable classes for String
		//String Builder
		//String Buffer
		
		
		
		
	}

}

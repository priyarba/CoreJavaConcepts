package StringManipulation_25;

import java.util.Arrays;

public class StringManupulation {

	public static void main(String[] args) {
		
		String str="Hi, this is my java code and i love java";
		
		int len=str.length();
		System.out.println(len);//40
		
		//System.out.println("Lowest Index: "+0); //0
		System.out.println("Highest Index: "+(len-1)); // 39
		
		System.out.println(str.charAt(0)); //H
		System.out.println(str.charAt(20));//c
		System.out.println(str.charAt(39));//a
		//System.out.println(str.charAt(40)); //StringIndexOutOfBoundException
		
		System.out.println(str.indexOf('H'));//0
		System.out.println(str.indexOf(' ')); //3
		
		System.out.println(str.indexOf('i')); //1 -First Occurrence
		//System.out.println(str.indexOf('i', 2)); //6 - Second Occurrence
		System.out.println(str.indexOf('i', str.indexOf('i')+1)); //6 - Second Occurrence
		
		//3rd Occurance
		int secondOccurance=str.indexOf('i', str.indexOf('i')+1);
		System.out.println(str.indexOf('i', secondOccurance+1)); //9
		
		System.out.println(str.indexOf('i', str.indexOf('i', str.indexOf('i')+1)+1)); //9
		
		//4th Occurance
		int thirdOccurance=str.indexOf('i', str.indexOf('i', str.indexOf('i')+1)+1);
		
		System.out.println(str.indexOf('i', thirdOccurance+1)); //29
		
		System.out.println(str.indexOf('i', str.indexOf('i', str.indexOf('i', str.indexOf('i')+1)+1)+1)); //29
		
		//Use case of indexOf
		String msg="Welcome Priya";
		if(msg.indexOf("Priya")==8) {
			System.out.println("Admin is present -- PASS");
		}
		else {
			System.out.println("Admin is not present -- FAIL");
		}
		
		//2. 
		String m="By creating an account you will be able to shop faster";
		if(m.indexOf("shop faster")>=0) {
			System.out.println("PASS");
		}
		
		//trim()
		
		String t1="  hello world   ";
		System.out.println(t1.trim()); //removes spaces from start and end
		
		//lower case and upper case
		String m2="Selenium";
		System.out.println("Lower case: "+ m2.toLowerCase());
		System.out.println("Upper case: "+m2.toUpperCase());
		
		// replace
		String dob="23-11-1993";
		System.out.println(dob.replace('-', '/'));
		
		String m3="  hello world  ";
		System.out.println(m3.replace(" ", ""));
		
		//contains
		String test="I love Java coding";
		System.out.println(test.contains("Java")); //true
		System.out.println(test.contains("java")); //false
		
		if(test.contains("love")) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		 
		
		//equals:
		String r1="Hello Selenium";
		String r2="Hello selenium";
		
		System.out.println(r1.equals(r2));//false
		System.out.println(r1.equalsIgnoreCase(r2)); //true
		
		//Split
		String lang="JAVA_PYTHON_RUBY_JAVASCRIPT";
		String lg[]=lang.split("_");
		System.out.println(lg[0]);
		System.out.println(lg.length);
		System.out.println(Arrays.toString(lg));
		//after split is applied it returns String  array 
		
		String pop="xXHelloXxXSeleniumxXTestingXxXGoogleX";
		
		String pp[]=pop.split("xX");
		System.out.println(pp[0]);//nothing
		System.out.println(pp[1]);//HelloX
		System.out.println(pp[2]);//Selenium
		System.out.println(pp[3]);//TestingX
		System.out.println(pp[4]);//GoogleX
		
		//System.out.println(pp[5]);//ArrayIndexOutOfBound
		
		System.out.println(Arrays.toString(pp));//[, HelloX, Selenium, TestingX, GoogleX]
		
		System.out.println("naveen;automation;labs".split(";")[0]); //naveen
		
		//Fetch last string array
		String otp="your otp number is 12345";
		String ot[]=otp.split(" ");
		System.out.println(ot[ot.length-1]);
		
		
		
		
		
	}

}

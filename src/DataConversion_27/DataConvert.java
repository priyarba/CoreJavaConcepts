package DataConversion_27;

import java.util.Arrays;

public class DataConvert {

	public static void main(String[] args) {
		
		//1. String to int
		String x="100";
		System.out.println(x+20);//10020
		
		int i=Integer.parseInt(x);//100
		System.out.println(i+20); //120
		
		System.out.println(Integer.MIN_VALUE); //-2147483648
		System.out.println(Integer.MAX_VALUE); //2147483647
		
		System.out.println(Byte.MIN_VALUE); //-128
		System.out.println(Byte.MAX_VALUE); //127
		
		//-------------------------------------------
		String y="100A";
		//int j=Integer.parseInt(y); //NumberFormatException
		int j=Integer.parseInt(y.replace("A", ""));//120
		System.out.println(j+20);
		
		//2. String to Double
		
		String s="100.33";
		Double d=Double.parseDouble(s);//10.33
		System.out.println(d);
		
		//3. Integer to String
		int t=100;
		String s1=String.valueOf(t);
		System.out.println(s1);//"100"
		System.out.println(s1+20);//10020
		
		//4. Double to String:
		double marks=200.33;
		String m1=String.valueOf(marks); //"200.33"
		System.out.println(m1+20);//200.3320
		
		//5.char to String:
		char c='A';
		String cs=String.valueOf(c);//"A"
		System.out.println(cs+20); //A20
		
		//6. String to Boolean
		String tr="TRUE"; //true/TRUE
		Boolean b = Boolean.parseBoolean(tr);//true
		if(b) {
			System.out.println("PASS");
		}
		
		//7. Boolean to String:
		boolean gr = true;
		String yr=String.valueOf(gr);//"true"
		System.out.println(yr+20); //true20
		
		//char [] to String
		char cd[]= {'s','e','l','e','n','i','u','m'};
		String sd = String.valueOf(cd);
		System.out.println(sd); // selenium
		
		//
		Integer v = 100; //Integer class is non primitive
		Integer v2=100;
		int v1 = v.intValue(); //int is primitive
		System.out.println(v1); //100
		
		if(v==v2) {
			System.out.println("hi"); //hi
		}
		
		if(v.equals(v2)) {
			System.out.println("Hello"); // hello
		}
		
		//primitive data compare: ==
		//non primitive data compare: .equals
		
		
		//
		String rest="I love \"Java\" code"; //Expected o/p: I love "Java" code
		System.out.println(rest); //I love "Java" code
		
		//String data = "Priya;Biradar;Canada;238478928;Ontario";
		//String info[]=data.split(";");
		
		String data = "Priya|Biradar|Canada|238478928|Ontario";
		String info[]=data.split("\\|"); //for few delimiters we need to use double back slash
		//String info[]=data.split("\\.");
		System.out.println(Arrays.toString(info));//[Priya, Biradar, Canada, 238478928, Ontario]
		
		
		//Knowledge
		//octal number to decimal number: base 8
		int n=053; // Octal number
		System.out.println(n);//43
		//053 = (0 × 8²) + (5 × 8¹) + (3 × 8⁰) = 43
		//https://www.rapidtables.com/convert/number/octal-to-decimal.html
		
		
		
		
		
		
		
	}

}

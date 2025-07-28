package StringManipulation_25;

import java.util.Arrays;

public class StringReverse {
	
	public static String reverse(String str) {
		
		//Null check
		if(str==null) {
			throw new RuntimeException("VALUES CANNOT BE NULL");
		}
		
		//length == 1 or 0
		if(str.length()==1 || str.length()==0) {
			return str;
		}
	
		int len=str.length();
		String rev="";
		for(int i=len-1 ; i>=0 ; i--) {
			rev=rev + str.charAt(i);
		}
		return rev;
	}

	public static void main(String[] args) {
		
		String s="Selenium";
		String r1=reverse(s);
		System.out.println(r1);
		
		//TCs:
		System.out.println(reverse("testing"));
		System.out.println(reverse(""));
		System.out.println(reverse(" "));
		//System.out.println(reverse(null));
		System.out.println(reverse("test "));
		System.out.println(reverse("123"));
		System.out.println(reverse("null"));
		
		//-------------------------------------------------------------------------------
		String s2="Java Python Ruby";
		String ar[]=s2.split(" "); //[Java, Python, Ruby]
		
		//Reverse each word
		for(int i=0; i<ar.length; i++) {
			ar[i]=reverse(ar[i]);
		}
		
		//Print as sentence, not as array
		String result=String.join(" ", ar);
		System.out.println(result);//avaJ nohtyP ybuR
		
		
		
		
				
	}

}

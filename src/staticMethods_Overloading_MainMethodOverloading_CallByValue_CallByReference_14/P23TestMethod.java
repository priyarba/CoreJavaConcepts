package staticMethods_Overloading_MainMethodOverloading_CallByValue_CallByReference_14;

public class P23TestMethod {
	
	public void getMail() {
		System.out.println("Get Mail");
	}
	
	//method overloading: both static and non static methods can be overloaded
	public static void sendmail() {
		System.out.println("Send mail");
	}
	
	public static void sendmail(int a) {
		System.out.println("Send mail");
	}
	
	public static void sendmail(int a,int b) {
		System.out.println("Send mail");
	}
	
	public void sendmail(String a) {
		System.out.println("Send mail");
	}

	public static void main(String[] args) {
		
		//How to call static methods:
		//1. Using the class name:
		P23TestMethod.sendmail();
		
		//2. within the same class, use it directly:
		sendmail();
		
		//How to call Non-Static methods: we need to create the object:
		P23TestMethod obj=new P23TestMethod();
		obj.getMail();
		
		//we can also call static method by object
		obj.sendmail(); //warning -- not recommended
		
		
		


	}

}

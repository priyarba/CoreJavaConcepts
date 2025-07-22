package staticMethods_Overloading_MainMethodOverloading_CallByValue_CallByReference_14;

public class P25MethodChaining {
	
	//Non static methods are stored in heap memory within the same obj(All non static methods are part of same object body)
	//Hence, non static methods can be called directly among each other.
	public void m1() {
		System.out.println("m1 method");
		m2();
	}
	
	public void m2() {
		System.out.println("m2 method");
		m3();
	}
	//Calling static method inside non static method: directly or by using class name
	public void m3() {
		System.out.println("m3 method");
		t1();
	}
	//Calling non static method(m4) into static method (t3) : Create an object of class
	public void m4() {
		System.out.println("m4 method");
	}
	
	//Similarly, all static methods are saved in CMA, hence they can be called directly among each other
	
	public static void t1() {
		System.out.println("t1 method");
		t2();
	}
	
	public static void t2() {
		System.out.println("t2 method");
		t3();
	}
	
	public static void t3() {
		System.out.println("t3 method");
		P25MethodChaining obj1=new P25MethodChaining();
		obj1.m4();
	}
	
	//Non-static is calling non-static : direct calling
	//Static calling static : Direct calling/ Calling by class name
	//Non static calling static : Direct calling/ Calling by class name
	//Static calling non-static: Create object of the class and then call
	

	//JVM
	public static void main(String[] args) {

		P25MethodChaining obj=new P25MethodChaining();
		obj.m1();
		
		P25MethodChaining.t1();
		
	}

}

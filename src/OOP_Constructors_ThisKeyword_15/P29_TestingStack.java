package OOP_Constructors_ThisKeyword_15;

public class P29_TestingStack {
	
	public void m1() {
		int d=12;
		System.out.println("m1 method");
		m2();
	}
	
	public void m2() {
		int g=90;
		System.out.println("m2 method");
		m3();
	}
	
	public void m3() {
		int k=5;
		System.out.println("m3 method");
//		m1();
	}

	public static void main(String[] args) {
		int p=10;
		P29_TestingStack obj=new P29_TestingStack();
		obj.m1();	
	}
	
	//Stack memory stores obj ref variables, local variables and execution stack
		//Infinite loop: this will give stackOverflow error
		//Execution happens in stack memory - Stack execution
		//LIFO(Last in first out) - memory allocation and de-allocation in stack memory
		//Garbage collector is used for heap memory

}

package SuperKeyword_21;

public class Honda_04 {
	
	public Honda_04() {
		this(10); // Calling another constructor in the same class
		//super(10);// not allowed
		
		//this() also should be the first statement in the constructor. hence super and this cannot be used together.
		System.out.println("Honda--Default Constructor");
	}
	
	public Honda_04(int a) {
		//this(10);//recuerive constructor call not allowed
		System.out.println("Honda--1 param Constructor: " + a);
	}
	
	public Honda_04(int a, int b) {
		
		System.out.println("Honda--2 param Constructor: " + (a+b));
	}

}

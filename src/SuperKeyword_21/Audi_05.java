package SuperKeyword_21;

public class Audi_05 extends Car_01{
	
	public Audi_05() {
		System.out.println("Audi -- Default Constructor");
	}
	
	public Audi_05(int a) {
		super(30); //super constructor should be the first statement in the constructor
		//it is used to call parent class constructor
		//Super constructor cannot be called more than once in a constructor
		System.out.println("Audi - 1 param Constructor: " + a);
	}
	
	public Audi_05(int a, int b) {
		super(10,10);
		System.out.println("Audi - 2 param Constructor: " + (a+b));
	}

}

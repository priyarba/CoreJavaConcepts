package SuperKeyword_21;

public class Car_01 extends Vehicle_06{
	//int speed = 100;
	//Constructors
	public Car_01() {
		System.out.println("Default Constructor");
	}
	
	public Car_01(int a) {
		System.out.println("1 param Constructor: " + a);
	}
	
	public Car_01(int a, int b) {
		
		System.out.println("2 param Constructor: " + (a+b));
	}
	
	//Methods
	public void start() {
		System.out.println("Car --Start");
	}
	
	public void refuel() {
		System.out.println("Car --Refuel");
	}
	
	//super:
	//1. is used to call parent class constructor from the child class constructor
	//2. but its should be used as the first statement in the child class constructor
	//3. is used to call parent class vars/methods in the child class
	//4. if child class has overridden methods(start), and if we want to call parent class(start) method
	//we can use super.start()
	//5. if immediate parent class has no vars/methods, then super can be used to call vars/methods from grandparent class
	//6. super is only applicable for child classes.
	
	//this:
	//1. this keyword is used to initialize the class variables with the local variables
	//2. can be used in methods and constructors
	//3. can be used in the same class for the same class constructor calling.
	//4. this() keyword in constructor should be the first statement in the constructor.
	//5. this() and super() cannot be used together in the same constructor.
	//6. Recursive constructor calling is not allowed.
	//7. we can return this keyword from a method/ function: Builder Pattern

}

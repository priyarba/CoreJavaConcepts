package AbstractionConcept_20;

public abstract class Page {
	//Abstract Class: Can have have both abstract and non abstract methods.
	//To define abstract methods we need to mention abstract keyword to the method name
	//to not mandatory to have abstract methods in abstract class
	//0% Abstraction : Yes
	//100% Abstraction : Yes (Like interface)
	//Partial Abstraction : Yes
	
	//We cannot create an object of Abstract class 
	//But we can have constructor of Abstract class: 
	//And it will be called when you create an object of the child class
	//Sequence of calling the constructor: First parent class constructor, then child class constructor
	
	//Its mandatory to call default constructor, when any parameterized constructor is called.
	
	public Page() {
		System.out.println("Page constructor -- Default");
	}
	
	//abstract methods
	
	public abstract void title();
	public abstract void url();
	
	//Non abstract methods

	public void loading() {
		System.out.println("Page Loading in 20secs");
	}
	
	public final void displayLogo() {
		System.out.println("myLogo.jpg");
	}
}

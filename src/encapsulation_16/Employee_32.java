package encapsulation_16;

public class Employee_32 {
	
	//private class variables
	private String name;
	private int age;
	private double salary;
	private boolean isPerm;
	
	//public methods : getter /setter
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public boolean isPerm() {
		return isPerm;
	}
	public void setPerm(boolean isPerm) {
		this.isPerm = isPerm;
	}
	
	//public constructor
	// Constructor also behaves like a setter method
	//Constructor helps to set the values in the beginning. But setter method helps to update the values later as well.
	public Employee_32(String name, int age, double salary, boolean isPerm) {
		super();
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.isPerm = isPerm;
	}
	
	//Encapsulation is a way of restricting access to certain details of an object and exposing only the necessary details.
	//Hiding the implementation details of an object is called encapsulation.	
	//Both variables and methods can be encapsulated using private access modifier.
	
	//Private variables can be accessed in 2 ways
	//1. Using getter and setter methods (initialize values)
	//2. Using constructor (update values)
	
	//Private methods can be accessed by calling them within public method of same class. 
	//Then calling that public method by creating object of the class.
	
	//How to restrict creating object of a class?
	//We can restrict creating object of a class by making constructor private.
	
	//super() is used to call the parent class constructor.
}

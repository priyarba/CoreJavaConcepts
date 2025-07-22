package InterfaceConcept_19;

public interface USMedical_44 extends WHO_49{
	
	int MIN_FEE=100;
	//interface variables are static and final in nature by DEFAULT
	
	//Only method declaration, no method body
	//only method prototype
	//Cannot create object of interface
	//cannot create the constructor of the interface
	//Abstract Methods: A method without a body(Only for non static methods)
	//Static method with body
	
	
	
	public void physioServices();
	public void oncologyServices();
	public void dentalServices();
	
	public void emergencyServices();
	
	//Can I have a method with body? : Yes
	//after JDK 1.8:
	//1.we can have a method with body but with static method:
	
	public static void billing() { //Static method cannot be overridden
		System.out.println("US Medical -- billing");
	}
	
	//2. we can have non static method with the method body, but it should be written with default keyword:
	//Can we override the default method of interface: YES, by changing default to public in child class
	default void medicalInsurance() {
		System.out.println("US--Medical Insurance");
	}
	
	//Private non static method: abstract? not allowed
	//private void freeMedical();
	
	//final method: abstract?: not allowed
	//public final void medicalResults();

}

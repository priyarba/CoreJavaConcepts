package inheritenceConcept_17;

//extends keyword is used to inherit properties from parent class to child class
public class BMW_39 extends Car_38 {
	
	int speed=200;
//Overriding is applied only on methods, not on variables or constructors.
	//Override annotation is used to indicate that a method is overriding a method from its superclass
	// it helps to differentiate which method is overridden and which is not
	
	@Override // this annotation is optional but it is a good practice to use it
	public void start() {
		System.out.println("BMW --- start");
	}
	
	public void autoParking() {
		System.out.println("BMW --- auto parking");
	}	
	
	// Static methods cannot be overridden. But can be overloaded.
	// this is method hiding
//	@Override
	public static void billing() {
		System.out.println("BMW -- billing");
	}
	
	//Private methods cannot be overridden, But they can be overloaded.
	//@Override
	private void getCarInfo() {
		System.out.println("BMW -- get car info");
	}
	
//	public final void cruise() {
//		System.out.println("Car -- cruise");
//	}
	
	@Override
	public void engine() {
		System.out.println("BMW -- engine");
	}
	
	//Truck class cannot be another parent of BMW.
	//In oder to utilize Truck class methods, we can create an object and call its methods.
	
	public void bmwLoading() {
		Truck_43 t=new Truck_43();
		//BMW class is having truck class object and is able to access its methods: Composition
		t.heavyLoading(); // Truck -- heavy loading
	}
}

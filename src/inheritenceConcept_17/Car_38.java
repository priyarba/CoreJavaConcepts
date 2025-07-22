package inheritenceConcept_17;

public class Car_38 extends Vehicle_42{
	
	int speed=100;
	int price=70;
	
	public void start() {
		System.out.println("Car -- start");
	}
	
	public void stop() {
		System.out.println("Car -- stop");
	}
	
	public void refuel() {
		System.out.println("Car -- refuel");
	}
	
	public static void billing() {
		System.out.println("car -- billing");
	}
	
	private void getCarInfo() {
		System.out.println("Car -- get car info");
	}
	
	public void getInfo() {
		getCarInfo();
	}
	
	//Final methods cannot be overridden.
	//Final keyword is used to prevent overriding
	public final void cruise() {
		System.out.println("Car -- cruise");
	}
	
	//If the parent class is declared final, it cannot be the parent
	//Final class - to prevent inheritance

}

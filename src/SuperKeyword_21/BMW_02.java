package SuperKeyword_21;

public class BMW_02 extends Car_01 {
	
	int speed = 200;
	
	@Override
	public void start() {
		System.out.println("BMW -- Start");
		super.start(); //calling parent class method
		//super keyword is used to call parent class method or constructor
	}
	
	public void autoParking() {
		System.out.println("BMW -- Auto Parking");
		super.refuel();
	}
	
	public void displaySpeed() {
		System.out.println("Speed is :"+speed);//200
		System.out.println("Parent Speed is :"+ super.speed);//50
	}

}

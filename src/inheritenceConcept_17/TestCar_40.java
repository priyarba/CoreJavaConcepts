package inheritenceConcept_17;

public class TestCar_40 {

	public static void main(String[] args) {

		BMW_39 b=new BMW_39();
		b.start(); // BMW --- start -->overidden method
		b.stop();//Car -- stop --> Inherited method
		b.refuel();//Car -- refuel --> Inherited method
		b.autoParking(); //BMW --- auto parking --> individual method of BMW class
		BMW_39.billing();//BMW -- billing
		//b.cruise(); //you can call the final method from parent to child. But it cannot be overridden in child class.
		b.getInfo();
		//But is this method is not present in child class, parent method will be called
		b.engine(); //Vehicle -- engine - GRAND parent method
		System.out.println("BMW Speed: "+b.speed); // 200 --> child class variable);
		
		b.bmwLoading(); // Truck -- heavy loading --> Composition: BMW class is having Truck class object and is able to access its methods
		
		System.out.println(b.price);
		System.out.println("**************");
		
		// If we create an object of parent class, then overridden method will not be called
		Car_38 c=new Car_38();
		c.start(); // Car --- start
		c.stop(); // Car -- stop
		c.refuel(); // Car -- refuel
		Car_38.billing(); // Car -- billing
		System.out.println("CAR Speed: "+c.speed); // 100 --> parent class variable
		
		System.out.println("**************");
		
		//Audi
		Audi_41 a=new Audi_41();
		a.start(); // Audi --- start
		a.stop(); // Car -- stop 
		a.refuel(); // Car -- refuel
		a.theftSafety();// Audi --- theft safety
		
		System.out.println("**************");
		
		//TOP CASTING / UP CASTING:
		//Child class object can be referred by parent class reference variable : Top Casting/Up casting
		//Can access all the overridden methods and inherited methods
		//Can not access individual methods of child class
		Car_38 c1=new BMW_39(); // Top Casting-- "IS-A relationship"
		c1.start(); // BMW --- start --> Overridden method
		c1.stop(); // Car -- stop --> Inherited method
		c1.refuel(); // Car -- refuel --> Inherited method
		c1.engine(); // Vehicle -- engine - GRAND parent method
		
		System.out.println("**************");
		//child class object can be referred by GRAND parent class reference variable: Top Casting/Up casting
		Vehicle_42 v=new BMW_39(); // "IS-A relationship"	
		v.engine(); // Overridden method from Vehicle class
		
		
		//DOWN CASTING:
		//Parent class object can be referred by child class reference variable: Down Casting
		
		BMW_39 b1=(BMW_39) new Car_38(); // Down Casting
		BMW_39 b2=(BMW_39) new Vehicle_42();// Down Casting
		//At the runtime, it will throw ClassCastException
		
	}
//While inheritance, when same method is present in both parent and child class
	//1. with same name
	//2. with same number of parameters
	//3. with same sequence of parameters
	//4. business logic/ number of lines does not matter
	//5. with the same return type
	//preference will be given to child class method -- method overriding
	
	//Method overriding: polymorphism at runtime: Runtime Polymorphism: Dynamic polymorphism
	// Decision is made at the runtime on which method should be called .
	
	
	
	
	
}

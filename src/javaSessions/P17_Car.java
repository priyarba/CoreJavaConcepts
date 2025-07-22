package javaSessions;

public class P17_Car {
	String name;
	int price;
	String modelNumber;
	static final int wheels=4;
	
	//final keyword is used to make the value constant
	
	//java will not store static variables in heap or stack memory
	//Static values will be stored in CMA (Common memory allocation)
	//permanent generation-->metaspace

	public static void main(String[] args) {
		
		//static int p=10; // local variable cannot be static
		
		P17_Car c1=new P17_Car();
		c1.name="BMW";
		c1.price=60;
		c1.modelNumber="x3";
		
		P17_Car c2=new P17_Car();
		c2.name="Audi";
		c2.price=65;
		c2.modelNumber="q3";
		
		P17_Car c3=new P17_Car();
		c3.name="Honda";
		c3.price=25;
		c3.modelNumber="civic";
		
		//how to access static variables:
		//1. using the class name
		System.out.println(P17_Car.wheels);
		
		//2. directly
		System.out.println(wheels);
		
		//3. can I access a variable using obj reference
		System.out.println(c2.wheels); // The static field P17_Car.wheels should be accessed in a static way
		
		// How to acess non static variales:
		//1. By creating object of a class
		System.out.println(c1.modelNumber);
		
		
		

	}

}

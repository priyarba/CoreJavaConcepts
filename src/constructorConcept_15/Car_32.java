package constructorConcept_15;

public class Car_32 {
	
	String name;
	String color;
	double price;
	String model;
	String chasisNumber;	
	
	public Car_32(String name, String color) {
		this.name = name;
		this.color = color;
	}

	public Car_32(String name, double price) {
		this.name = name;
		this.price = price;
	}

	public Car_32(String name, String color, double price, String model) {
		
		this.name = name;
		this.color = color;
		this.price = price;
		this.model = model;
	}

	public Car_32(String name, String color, double price, String model, String chasisNumber) {
		
		this.name = name;
		this.color = color;
		this.price = price;
		this.model = model;
		this.chasisNumber = chasisNumber;
	}

	public static void main(String[] args) {

		Car_32 c1=new Car_32("BMW", 50.44);
		Car_32 c2=new Car_32("BMW", "Red", 80.44, "x3");
		Car_32 c3=new Car_32("Audi", "Green", 75.44, "q3", "1323dwsf");
		
		System.out.println(c1.name+" "+c1.price+" "+c1.color+" "+c1.model+" "+c1.chasisNumber);
		System.out.println(c2.name+" "+c2.price+" "+c2.color+" "+c2.model+" "+c2.chasisNumber);
		System.out.println(c3.name+" "+c3.price+" "+c3.color+" "+c3.model+" "+c3.chasisNumber);
	}

}

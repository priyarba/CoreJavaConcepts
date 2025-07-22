package AccessModifiers_24;

public class Car_01 {
	
	// Class cannot be private; public abstract and final are permitted.
	
	//Data members: vars+methods+constructor: rule will be same
	String name; // default
	public int price;
	protected String color;
	private String chasisNum;
	
	void m1() {
		System.out.println("Default Method");
	}
	
	private void m2() {
		System.out.println("Private Method");
	}
	
	protected void m3() {
		System.out.println("Protected Method");
	}
	
	public void m4() {
		System.out.println("Public Method");
	}

	public static void main(String[] args) {
		
		Car_01 c=new Car_01();
		
		//Variables
		c.chasisNum="123";
		c.name="Ambasadar";
		c.color="white";
		c.price=100;
		//Within same class all type of access modifiers are accessible.
		
		//protected constructor cannot be accessed from different package parent class.
		
		//Methods
		c.m1(); // Default
		c.m2(); //private
		c.m3(); // Protected
		c.m4(); // public
	}

}

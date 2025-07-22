package AccessModifiers_24;

public class BMW_02 extends Car_01{

	public static void main(String[] args) {
		
		BMW_02 b= new BMW_02();
		
		//Variables
		b.color="pink"; //car
		b.name="BMW"; //Car
		b.price=1233; //Car
		
		//Same package subclass/ child class: 
		//1. default, protected, public are accessible
		//2. private is not accessible
		
		//Methods
		b.m1(); // Default
		b.m3(); // protected
		b.m4(); // public
	}

}

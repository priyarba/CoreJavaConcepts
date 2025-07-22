package AccessModifiers_24;

public class Cycle_03 {

	public static void main(String[] args) {
		
		Car_01 c1=new Car_01();
		c1.name="Cycle";
		c1.color="Black";
		c1.price=200;
		
		//Same Package non-subclass(No parent child relation):
		//1. default, protected, public are accessible
		//2. private is not accessible
		
		//methods:
		c1.m1(); // Default
		c1.m3(); //protected
		c1.m4(); //public

	}

}

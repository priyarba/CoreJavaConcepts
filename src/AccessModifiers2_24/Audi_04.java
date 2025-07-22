package AccessModifiers2_24;

import AccessModifiers_24.Car_01;

public class Audi_04 extends Car_01{
//Inheritance can be done from different package
	public static void main(String[] args) {
		
		Audi_04 a = new Audi_04();
		a.color="Blue"; //protected
		a.price=39842; //public
		
		//Different package subclass/child class:
		//1. protected and public can be accessed
		//2. Default and private are not accessible
		
		//methods
		a.m3();//protected
		a.m4(); //public
	}

}

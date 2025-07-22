package AccessModifiers2_24;

import AccessModifiers_24.Car_01;

public class Truck_05 {

	public static void main(String[] args) {
		
		Car_01 c2=new Car_01();
		c2.price=2334; //public
		
		//Different package non subclass(No parent child relation):
		//1. Only public is accessible
		//2. Default, protected, private are not accessible
		
		//methods:
		c2.m4(); //public
	}

}

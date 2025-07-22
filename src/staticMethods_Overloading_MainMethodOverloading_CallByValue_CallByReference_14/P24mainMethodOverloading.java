package staticMethods_Overloading_MainMethodOverloading_CallByValue_CallByReference_14;

public class P24mainMethodOverloading {
	
	
//JVM -- PSVM(Sting [])
	public static void main(String[] args)
	//public static void main(String[] a) // also works
	{
		//Method overloading: same methosd name with different type or different number of parameters.
		//Main is static bcoz its gets stored in CMA(Common memory allocation) 
		//and if main method is NOT static, jvm have to create the object of the class , everytime the main method is called 
		System.out.println("Hello");
		P24mainMethodOverloading.main(10);
	}
	
	public static void main(int a) {
		System.out.println("Hi");
		P24mainMethodOverloading.main(a, 30);
	}
	
	public static void main(int a, int b) {
		System.out.println("Bye "+(a+b));
	}

}

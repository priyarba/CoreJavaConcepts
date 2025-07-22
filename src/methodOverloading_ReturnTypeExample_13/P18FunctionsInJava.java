package methodOverloading_ReturnTypeExample_13;

public class P18FunctionsInJava {
	
	//functions or methods in Java:
			//input ---> return
			//input --> no return
			//no input --> no return
			//no input --> return
			
			//Functions are independent to each other
			//functions are parallel to each other
			//Can not create a function inside another function
			//But I can call a function from another function
			
			// Data members:
				//1. class variables: static and non static
				//2. class methods/function: static and non static
			
	//1.no input and no return:
	//void -- function does not return anything (no return keyword)
	public void test() {
		System.out.println("test method");
	}
	
	public void calc() {
		System.out.println("calc method");
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);//30
	}
	
	//2. No input, some return
	public int getNumber() { //0 param
		System.out.println("get Number");
		int fee=100;
		int tax=20;
		int totalFee=fee+tax;
		return totalFee; 
		
	}
	
	public String getTrainerName() {
		System.out.println(" Get Trainer Name");
		return "Naveen";
	}
	
	public boolean isUserActive() {
		System.out.println("Checking user Status");
		return true;
		
	}
	
	//3. Some input and no return
	public void add(int a, int b) { // 2 parameters
		System.out.println("Adding two numbers");
		int sum=a+b;
		System.out.println(sum);
		
	}
	
	//4. Some input and some return
	public int addition(int a, int b) {
		System.out.println("Addind two int numbers");
		int s=a+b;
		return s;
	}
	
	//void with blank return
	public void click(String element) {
		System.out.println("clicking on element: "+ element);
		return;
	}
	

	public static void main(String[] args) {
		P18FunctionsInJava obj=new P18FunctionsInJava(); //object will be created inside heap memory
		obj.test();
		obj.calc();
		
		int t=obj.getNumber();
		System.out.println(t);
		
		String s=obj.getTrainerName();
		System.out.println(s);
		
		boolean flag=obj.isUserActive();
		System.out.println(flag);
		
		if(flag)
		{
			System.out.println("Login to app");
		}
		
		obj.add(10, 20);// values that we pass are arguments
		
		int p=obj.addition(12, 24);
		System.out.println(p);
		
	}

}

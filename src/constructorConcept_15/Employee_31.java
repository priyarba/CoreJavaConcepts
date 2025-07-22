package constructorConcept_15;

public class Employee_31 {
	
	String name;
	int age;
	double salary;
	char gender;
	boolean isPrem;
	
	//Constructor:
	//1. constructor name should be same as class name
	//2. it looks like a function but its not a function
	//3. constructor can not return anything, cannot be void also -- there is no return type
	//4. avoid business logic inside constructor; bocz constructor gets called as soon as the object is created
	//5. constructor is used to initialize a class(instance) variable with the help of local variables using this keyword.
	//6. constructor can be overloaded
	//7. constructor will be automatically called when we create an object of a class
	//8. Constructor will help to restrict the object creation 
	
	//Hidden constructor.. default constructor will be added by jvm if none of the constructors are defined.
	
	
	//Constructor Vs Function
	//1. constructor name should be same as class name; Function name can be anything
	//2. Constructor looks like function but not a function
	//3. constructor can not return anything, cannot be void also -- there is no return type; Function may or may not have return value
	//4. avoid business logic inside constructor; Function should have business logic
	//5. Function can be overloaded as constructors
	//6. Function will be called using the object ref name or static function will be called using class name
	//7.
	
//	public Employee() { //0 param / default constructor
//		System.out.println("Default const..");
//	}
//	
//	public Employee(int a) { 
//		System.out.println("1 param constructor: "+a);
//	}
//	
//	public Employee(double a) { 
//		System.out.println("1 param constructor: "+a);
//	}
	
	public Employee_31(String name, int age) {
		//this.Global=Local
		this.name=name;
		this.age=age;
	}
	
	public Employee_31(String name, int age, double salary, char gender) {
		//this.Global=Local
		this.name=name;
		this.age=age;
		this.salary=salary;
		this.gender=gender; 
	}
	
	//shortcut: right click->source-> generate constructor using fields

	public Employee_31(String name, int age, char gender, boolean isPrem) {
		super();
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.isPrem = isPrem;
	}

	public static void main(String[] args) {
		Employee_31 e1=new Employee_31("Priya", 30);
		System.out.println(e1.name+" "+e1.age+" "+e1.salary+" "+e1.isPrem);
		
		Employee_31 e2=new Employee_31("Rajesh", 35,100,'m');
		System.out.println(e2.name+" "+e2.age+" "+e2.salary+" "+e2.isPrem+" "+e2.gender);
		
		Employee_31 e3=new Employee_31("Naveen", 25, 'm', true);
		System.out.println(e3.name+" "+e3.age+" "+e3.salary+" "+e3.isPrem+" "+e3.gender);
	}
 
}

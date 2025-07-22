package staticMethods_Overloading_MainMethodOverloading_CallByValue_CallByReference_14;

public class P26CallBByReference {
	
	String name;
	int age;

	//Call By Value: whenever we call the method by passing a value.
	
	public void m1(int a) {
		System.out.println(a);
	}
	
	public static void t1(P26CallBByReference p1) { //p1=obj
		p1.m1(20);
		System.out.println(p1.name);
		System.out.println(p1.age);
	}
	
	public static void main(String[] args) {
		
		P26CallBByReference obj=new P26CallBByReference();
		System.out.println(obj.name);//null
		System.out.println(obj.age);//0
		
		obj.name="Priya";
		obj.age=23;
		
		//obj.m1(20); //call by value/argument
		
		P26CallBByReference.t1(obj); // call by reference
		
		System.out.println(obj.name);
		System.out.println(obj.age);
		

	}

}

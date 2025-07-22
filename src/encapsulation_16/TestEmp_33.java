package encapsulation_16;

public class TestEmp_33 {

	public static void main(String[] args) {
		
//Calling getter and setter methods of Employee_32 class
//		Employee_32 e1=new Employee_32();
//		e1.setName("Tom");
//		String n=e1.getName();
//		System.out.println(n);
//		
//		e1.setAge(30);
//		System.out.println(e1.getAge());
		
		// Calling constructor of Employee_32 class
		Employee_32 e1 = new Employee_32("Tom", 30, 50000.0, true);

		System.out.println(e1.getName()+" "+e1.getAge()+" "+e1.getSalary()+" "+e1.isPerm());
		
		//Using setter methods to update values
		e1.setAge(21);
		e1.setSalary(60000.0);
		System.out.println(e1.getName()+" "+e1.getAge()+" "+e1.getSalary()+" "+e1.isPerm());
		
		//EXAMPLE 2
		
		//Constructor
		Employee_32 e2=new Employee_32("Veena", 24, 243333, false);
		System.out.println(e2.getName()+" "+e2.getAge()+" "+e2.getSalary()+" "+e2.isPerm());
		
		//Setter method
		e2.setPerm(true);
		System.out.println(e2.getName()+" "+e2.getAge()+" "+e2.getSalary()+" "+e2.isPerm());
		
		
		//EXAMPLE 3
		Browser_34 b1 = new Browser_34();
		b1.launchBrowser();
		
		//EXAMPLE 4
		LoginPage_35 login=new LoginPage_35("priya", "Pwd123");
//		login.setUserName("priya");
//		login.setPassword("priya123");
		
		System.out.println(login.getUserName()+" "+login.getPassword());
		login.setPassword("proj123");
		System.out.println(login.getUserName()+" "+login.getPassword());
		
		LoginPage_35 l2=new LoginPage_35("Rajesh", "Test@2020");
		
	}

}

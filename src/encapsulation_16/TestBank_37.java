package encapsulation_16;

public class TestBank_37 {

	public static void main(String[] args) {
		//Calling using getter and setter
//		Bank_36 b1 = new Bank_36();
//		b1.setName("Pooja");
//		b1.setAge(15);
//		
//		System.out.println(b1.getName()+" " +b1.getAge());
		
		//Calling using constructor
		Bank_36 b2=new Bank_36("Pooja", 15, "12334344", "13243434");
		System.out.println(b2.getName()+" "+b2.getAge()+" "+b2.getAadharNumber()+" "+b2.getPhone());
		
		b2.openAccount();

	}

}

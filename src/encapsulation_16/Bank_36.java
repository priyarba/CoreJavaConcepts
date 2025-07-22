package encapsulation_16;

public class Bank_36 {
	
	private String name;
	private int age;
	private String aadharNumber;
	private String phone;
	
	//constructor:
	public Bank_36(String name, int age, String aadharNumber, String phone) {
		this.name = name;
		
		if(age>=15) {
		this.age = age;
		}
		
		this.aadharNumber = aadharNumber;
		this.phone = phone;
	}
	
	//getter and setter methods
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	
	//Add condition in setter method to restrict age
	public void setAge(int age) {
		if(age>=15) {
		this.age = age;
		}
	}
	public String getAadharNumber() {
		return aadharNumber;
	}
	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	//Business logic method
	public void openAccount() {
		if(this.age>=15) {
			System.out.println("Opening the account");
		}
		else {
			System.out.println("Age is less than 15");
		}
	}
	
	

}

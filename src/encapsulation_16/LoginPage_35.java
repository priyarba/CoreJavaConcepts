package encapsulation_16;

public class LoginPage_35 {
	
	private String userName;
	private String password;
	
	//Constructor
	
	public LoginPage_35(String userName, String password) {
		this.userName = userName;
		this.password = password;
	}
	// Getter and setter methods: Right click->Source > Generate Getters and Setters
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	 public void doLogin() {
		 System.out.println("enter username: "+getUserName());
		 System.out.println("enter password: "+getPassword());
		 System.out.println("Click on login button");
		 System.out.println("User is logged in");
	 }
	
	

}

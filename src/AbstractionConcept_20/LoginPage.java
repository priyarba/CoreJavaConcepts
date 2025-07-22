package AbstractionConcept_20;

public class LoginPage extends Page{
	
	public LoginPage() {
		System.out.println("LoginPage constructor -- Default");
	}

	@Override
	public void title() {
		System.out.println("Login -- Title");
	}

	@Override
	public void url() {
		System.out.println("Login -- url");
	}
	
	@Override
	public void loading() {
		System.out.println("Page Loading in 5secs");
	}
	
	public void doLogin() {
		System.out.println("Login -- doLogin");
	}

}

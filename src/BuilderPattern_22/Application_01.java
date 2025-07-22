package BuilderPattern_22;

public class Application_01 {
	
	public Application_01 login() {
		System.out.println("Login to app");
		return this;
	}
	
	public Application_01 login(String un, String pwd) {
		System.out.println("Login to app with : "+un+" and "+pwd);
		return this;
	}
	
	public Application_01 search(String productName) {
		System.out.println("Searching the Product: "+productName);
		return this;
	}
	
	public Application_01 search(String productName, int price) {
		System.out.println("Searching the Product: "+productName + "with Price: " + price);
		return this;
	}
	
	public Application_01 addToCart(String productName) {
		System.out.println("Adding to Cart: "+productName);
		return this;
	}
	
	public Application_01 doPayment(String upi) {
		System.out.println("Making payment using upi: "+ upi);
		return this;
	}
	
	public Application_01 doPayment(String cc, String cvv) {
		System.out.println("Making payment using cc: "+ cc +"cvv: "+cvv);
		return this;
	}
	
	public Application_01 generateOrder() {
		System.out.println("your order id is: "+ 1234);
		return this;
	}
	
	public Application_01 logout() {
		System.out.println("Logout from app");
		return this;
		
	}

}

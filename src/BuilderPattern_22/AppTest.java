package BuilderPattern_22;

public class AppTest {

	public static void main(String[] args) {
		Application_01 app = new Application_01();

		// workflow chain scenario: Builder Pattern
		// every methods of the same class returns this keyword.

		// 1.
		app.login("priya@gmail.com", "test123")
			.search("macbook pro")
				.addToCart("mackbook pro 16 inches")
					.doPayment("upi@upi")
						.generateOrder()
							.logout();
		
		//2.
		app.login("priya@gmail.com", "test123")
			.search("tshirt", 1000)
				.addToCart("nike tshirt")
					.logout();

		// this:
		// 1. to initialize the class variables with the local variables
		// 2. can be used with getter and setter: encapsulation
		// 3. same constructor calling
		// 4. return this from a function: Builder Pattern
	}

}

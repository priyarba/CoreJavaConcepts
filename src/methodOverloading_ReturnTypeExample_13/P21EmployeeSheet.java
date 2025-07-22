package methodOverloading_ReturnTypeExample_13;

public class P21EmployeeSheet {

	// Method Overloading: Poly(many)+morphism(forms)
	// Compile Time polymorphism (Static Polymorphism)
	// Bcoz complier is taking decision on the basis of number of arguments, which
	// method should be called.

	// within same class if we have multiple methods:
	// 1. with same method name
	// 2. with different number of parameters
	// 3. with different sequence of parameters
	// 4. return type doesn't matter here.

	// will be used for same functionality(login, search, payment etc)

	public int test() { // 0 param
		System.out.println("test 1 method");
		return 100;
	}

	public double test(int a) { // 1 param
		return 12.33;

	}

	public void test(String x) { // 1 param

	}

	public void test(String x, String y) {

	}

	public void test(int x, String y) {

	}

	public void test(String x, int y) {

	}

	// Use Cases:
	// Login
	public void login() {

	}

	public void login(String username, String password) {

	}

	public void login(String username, String password, int otp) {

	}

	// search:
	public void search() {

	}

	public void search(String name) {

	}

	public void search(String name, String color, int price) {

	}

	// payment:
	public void doPayment(String upi) {

	}

	public void doPayment(String upi, int cvv) {

	}

	public void doPayment(String upi, int cvv, int otp) {

	}

//uber:
//car booking:
	public void carBooking(String startPoint, String endPoint) {

	}

	public void carBooking(String startPoint, String endPoint, String carType) {

	}

	public void carBooking(String startPoint, String endPoint, String carType, int passengers) {

	}

//tax calculation
	public double calculateTax(int totalIncome, int bonus, int stocksProfit) {
		System.out.println("Calculating tax");
		double totalTax=((totalIncome*30)/100+(bonus*5)/100+(stocksProfit*2)/100);
		return totalTax;
	}
	
	public double calculateTax(int totalIncome, int bonus) {
		System.out.println("Calculating tax");
		double totalTax=((totalIncome*30)/100+(bonus*5)/100);
		return totalTax;
	}

	public static void main(String[] args) {

		P21EmployeeSheet em = new P21EmployeeSheet();
		em.test();

		em.search("Tshirt", "Black", 100);

	}

}

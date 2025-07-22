package ExceptionHandling_22;

public class AmazonTest_06 {

	public static void main(String[] args) {
		
		String browser="jjk";
		
		switch (browser) {
		case "Chrome":
			System.out.println("Launch Chrome");
			break;
			
		case "Firefox":
			System.out.println("Launch Chrome");
			break;
			
		case "Safari":
			System.out.println("Launch Chrome");
			break;
			
		case "edge":
			System.out.println("Launch Chrome");
			break;

		default:
			System.out.println("Please pass the correct browser name: "+ browser);
			throw new MyException_05("====WRONG BROWSER NAME====");
			
		}
		
		System.out.println("Launch URL");
		System.out.println("Login to application");
		System.out.println("Shop a product");
		System.out.println("Close browser");
	}

}

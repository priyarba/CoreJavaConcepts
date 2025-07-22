package methodOverloading_ReturnTypeExample_13;

public class P22Browser {
	
	public boolean launchBrowser(String browserName) {
		boolean flag=true;
		
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			System.out.println("Launch google chrome");
			break;
		case "firefox":
			System.out.println("Launch firefox");
			break;
		case "edge":
			System.out.println("Launch edge");
			break;
		case "safari":
			System.out.println("Launch safari");
			break;

		default:
			System.out.println("Please pass the right browser name: "+browserName);
			flag=false;
			break;
		}
		return flag;
	}

	public static void main(String[] args) {
		
		P22Browser br=new P22Browser();
		boolean flg=br.launchBrowser("firefox");
		System.out.println(flg);
		
		if(flg) {
			System.out.println("Launch is successful");
		}

	}

}

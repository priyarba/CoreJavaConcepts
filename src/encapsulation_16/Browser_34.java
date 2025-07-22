package encapsulation_16;

public class Browser_34 {
	public void launchBrowser() {
		System.out.println("Launching the browser...");
		checkRAMSize();
		checkBrowserUpdates();
		verifyStorage();
		checkBrowserPolicy();
	}
	
	private void checkRAMSize() {
		System.out.println("checkRAMSize");
	}
	
	private void checkBrowserUpdates() {
		System.out.println("checkBrowserUpdates");
	}
	
	private void verifyStorage() {
		System.out.println("verifyStorage");
	}
	
	private void checkBrowserPolicy() {
		System.out.println("checkBrowserPolicy");
	}

}

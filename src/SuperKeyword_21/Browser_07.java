package SuperKeyword_21;

public class Browser_07 {
	
	String name;
	double version;
	
	public void addBrowser(String name, double version) {
		this.name=name;
		this.version=version;
	}

	public static void main(String[] args) {

		Browser_07 b= new Browser_07();
		b.addBrowser("Chrome", 1.22);
	}

}

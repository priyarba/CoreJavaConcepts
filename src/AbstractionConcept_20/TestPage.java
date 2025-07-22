package AbstractionConcept_20;

public class TestPage {

	public static void main(String[] args) {

		LoginPage lg=new LoginPage();
		//Constructor sequence: Ist parent default const.. will be called and then child default constructor will be called
		
		//LoginPage lg=new LoginPage(10);
		//Const sequence: ISt parent default constructor will be called , then child parameretized const will be called
		
		lg.title(); 
		lg.url();
		lg.loading();
		lg.displayLogo();
		
		//We cannot create an object of Abstract class
		//Page p=new Page(); //Cannot instantiate the type Page
		
		//Top casting: child class object is referred by parent class reference variable
		Page p=new LoginPage();
		p.title();
		p.url();
		p.loading();
		p.displayLogo();
		//Individual methods of loginPage are not allowed
	}

}

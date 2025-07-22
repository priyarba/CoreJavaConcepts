package OOP_Constructors_ThisKeyword_15;

public class P30_RecursiveMethod {
	//A method is calling itself -- recursive method or function == recursion
	public static void getNum() {
		System.out.println("Get num");
		getNum();
	}

	public static void main(String[] args) {
		P30_RecursiveMethod.getNum();
		
		//StackOverflowError
	}

}

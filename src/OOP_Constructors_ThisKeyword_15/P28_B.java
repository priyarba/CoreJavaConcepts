package OOP_Constructors_ThisKeyword_15;

public class P28_B {

	public static void main(String[] args) {

		System.out.println("B - main");
		P27_A.main(args);
	}
	//Stack memory stores obj ref variables, local variables and execution stack
	//Infinite loop: this will give stackOverflow error
	//Execution happens in stack memory - Stack execution
	//LIFO(Last in first out) - memory allocation and de-allocation in stack memory
	//Garbage collector is used for heap memory

}

package methodOverloading_ReturnTypeExample_13;

public class P19Customer {
	
	//WAF: write a function
	//create a function: this will return the customer marks on the basis of given customer name
	//Name: getCustomerMarks(String Name)
	//return: marks(int)
	
	public int getCustomerMarks(String name) {
		System.out.println("Customer name is: "+ name);
		
		if(name.trim().equalsIgnoreCase("ravi")) {
			return 90;
		}
		else if(name.trim().equalsIgnoreCase("sandy")) {
			return 95;
		}
		else if(name.trim().equalsIgnoreCase("Teja")) {
			return 10;
		}
		else {
			System.out.println("Please pass the right customer name: "+ name);
			return -1;
		}
		
	}

	public static void main(String[] args) { // --parameter
		P19Customer c=new P19Customer();
		int marks=c.getCustomerMarks("tara");
		System.out.println(marks);
		//c.getCustomerMarks("Tara");
		
		if(marks>=0) {
			System.out.println("Print the marksheet");
			
		}
// main method is only used to create an object and call the methods 
	}

}

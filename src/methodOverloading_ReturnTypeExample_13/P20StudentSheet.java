package methodOverloading_ReturnTypeExample_13;

public class P20StudentSheet {

	//WAF: getStudentMarks(String Name)
	//return: marks(int)
	//0 to 100
	//student name is not found : return -1
	
	public int getStudentMarks(String name) {
		System.out.println("Student name: "+ name);
		
		switch(name.toLowerCase().trim()) {
		case "priya":
			return 90;
		case "ravi":
			return 10;
		case "shikha":
			return 100;
		default:
			System.out.println("please print the correct name: "+ name);
			return -1;
		
		}
	}
	public static void main(String[] args) {
		P20StudentSheet st=new P20StudentSheet();
		int m=st.getStudentMarks("ravi");
		System.out.println(m);
		
		if(m>0) {
			System.out.println("Print marksheet");
		}
		

		
	}

}

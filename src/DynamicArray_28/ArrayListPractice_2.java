package DynamicArray_28;

import java.util.ArrayList;

public class ArrayListPractice_2 {

	public static void main(String[] args) {

		ArrayList ar = new ArrayList(); //vc=10; pc=0
		
		//ArrayList featuers:
		//Allows Duplicate values
		//allows 1 or more null values
		//Order based collection
		
		System.out.println(ar.size()); //0
		
		ar.add(100); //0
		ar.add(200); //1
		ar.add(300); //2
		ar.add(400); //3
		
		System.out.println(ar.size());//4
		
		//.get()
		System.out.println(ar.get(3));//400
		//System.out.println(ar.get(4)); // IndexOutOfBoundsException
		
		System.out.println(ar.get(1));//200
		
		//remove
//		ar.remove(1);
//		
//		System.out.println(ar.get(1));//300
		
		
		//Print all the values of array
		System.out.println(ar); //  [100, 200, 300, 400]
		
		//Use for loop:
		//index loop:
		for (int i=0; i<ar.size(); i++) {
			System.out.println(ar.get(i)); //100 200 300 400
		}
		
		//
		
		ArrayList ar1=new ArrayList();
		ar1.add(100);
		ar1.add(12.33);
		ar1.add("testing");
		ar1.add(true);
		ar1.add('a');
		
		System.out.println(ar1); // [100, 12.33, testing, true, a]
		
		//ArrayList with Generics: can add only integer type data
		//1. Integer
		ArrayList<Integer> numList=new ArrayList<Integer>();
		numList.add(100);
		numList.add(100);
		
		//2. DOuble
		ArrayList<Double> marksList=new ArrayList<Double>();
		marksList.add(12.33);
		marksList.add(200.0);
		
		//3. String
		ArrayList<String> browserList= new ArrayList<String>();
		browserList.add("chrome");
		browserList.add("firefox");
		browserList.add("ie");
		
		//for each
		for(String e:browserList) {
			System.out.println(e);
			if(e.equals("chrome")) {
				System.out.println("enter url");
			}
		}
		
		//4. Object
		ArrayList<Object> empDataList=new ArrayList<Object>();
		empDataList.add("Tom");
		empDataList.add(30);
		empDataList.add(12.33);
		empDataList.add('m');
		empDataList.add(true);
		
		//empDataList.add(8, "Naveen");//java.lang.IndexOutOfBoundsException: Index: 8, Size: 5
		
		System.out.println(empDataList); // [Tom, 30, 12.33, m, true]
		
		empDataList.add(0, "Priya"); //data will be shifted to next index
		empDataList.set(0, "Biradar"); //data will be updated
		
		for(Object e:empDataList) {
			System.out.println(e);
		}
		
	}

}

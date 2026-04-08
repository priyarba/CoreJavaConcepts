package COLLECTIONS;

import java.util.ArrayList;
import java.util.Iterator;

public class P01_ArrayListConcept {

	public static <E> void main(String[] args) {
		int a[]=new int[3]; //static array -- size is fixed
		
		//Dynamic array -- ArrayList
		ArrayList ar= new ArrayList(); //warning -- generic is not specified(raw type)
		ar.add(10);//0
		ar.add(20);//1
		ar.add(30);//2
		
		System.out.println(ar.size()); //size=3
		
		ar.add(40);//3
		ar.add(50);//4
		ar.add(60);//5
		
		ar.add(12.33);
		ar.add('s');
		ar.add("Priya");
		
		System.out.println(ar.size());//size = 6
		System.out.println(ar.get(4)); // to get the value from an index
		
		//methods for adding:
		// add()
		// addAll()
		// removeAll()
		// retainAll()
		
		//to print all the values from arrayList: 
		//1. for loop
		//2. iterator
		
		//1. for loop
		for(int i=0;i<ar.size();i++) {
			System.out.println(ar.get(i));
		}
		
		//Generic vs non-generic
		ArrayList<Integer> ar1= new ArrayList<Integer>();
		ar1.add(100);
		
		ArrayList<String> ar2= new ArrayList<String>();
		ar2.add("Selenium");
		
		ArrayList<E> ar3 = new ArrayList<E>(); // when you are not sure on what kind of data types will be used
		
		//Interview qstn: How to store user defined class object into arrayList
		//Employee class objects:
		P02_Employee e1=new P02_Employee("Naveen",24,"QA");
		P02_Employee e2=new P02_Employee("Tom",25,"Dev");
		P02_Employee e3=new P02_Employee("Peter",28,"Admin");
		
		//create Arraylist:
		ArrayList<P02_Employee> ar4 = new ArrayList<P02_Employee>();
		ar4.add(e1);
		ar4.add(e2);
		ar4.add(e3);
		
		//iterator to traverse the values
		Iterator<P02_Employee> it =ar4.iterator();
		while(it.hasNext()) {
			P02_Employee emp = it.next();
			System.out.println(emp.name);
			System.out.println(emp.age);
			System.out.println(emp.dept);
		}
		
		System.out.println("*************");
		//***********************
		
		//addAll()
		
		ArrayList<String> ar5 = new ArrayList<String>();
		ar5.add("Selenium");
		ar5.add("Java");
		ar5.add("test");
		
		ArrayList<String> ar6 = new ArrayList<String>();
		ar6.add("QTP");
		ar6.add("JavaScript");
		ar6.add("dev");
		
		ar5.addAll(ar6);
		for(int i=0;i<ar5.size();i++) {
			System.out.println(ar5.get(i));
		}
		
		System.out.println("***************");
		
		//removeAll
		ar5.removeAll(ar6);
		for(int i=0;i<ar5.size();i++) {
			System.out.println(ar5.get(i));
		}
		
		System.out.println("***************");
		
		//retainAll -- prints only common data
		//Interview qstn
		ArrayList<String> ar7 = new ArrayList<String>();
		ar7.add("Selenium");
		ar7.add("Java");
		ar7.add("test");

		ArrayList<String> ar8 = new ArrayList<String>();
		ar8.add("test");
		ar8.add("JavaScript");
		ar8.add("dev");
		
		ar7.retainAll(ar8);
		
		for(int i=0; i<ar7.size();i++) {
			System.out.println(ar7.get(i));
		}

	}

}

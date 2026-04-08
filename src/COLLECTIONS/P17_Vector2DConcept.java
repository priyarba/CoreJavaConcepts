package COLLECTIONS;

import java.util.Vector;

public class P17_Vector2DConcept {

	public static void main(String[] args) {
		
		Vector<String> langVector = new Vector<String>();
		langVector.add("Java");
		langVector.add("JavaScript");
		langVector.add("Python");
		langVector.add("Ruby");
		langVector.add("C++");

		//create 2D vector: vector inside vector:
		Vector osVector = new Vector();
		osVector.add(langVector); //0
		
		System.out.println(osVector); //[Java, JavaScript, Python, Ruby, C++]
		
		for(int i=0; i<langVector.size(); i++) {
			String str = (String)((Vector)osVector.get(0)).get(i); //Java JavaScript Python Ruby C++
			System.out.println(str);
		}
	}

}

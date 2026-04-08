package COLLECTIONS;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapToArrayList_P10 {

	public static void main(String[] args) {
		
		HashMap<String, Integer> companyMap = new HashMap<String, Integer>();
		companyMap.put("Google", 10000);
		companyMap.put("Walmart", 20000);
		companyMap.put("Amazon", 30000);
		companyMap.put("Facebook", 50000);
		companyMap.put("Cisco", 60000);
		
		System.out.println("Company Map size: " + companyMap.size());
		
		Iterator it = companyMap.entrySet().iterator();
		while(it.hasNext()) {
			Map.Entry pairs =(Map.Entry) it.next();
			System.out.println(pairs.getKey() + " = " + pairs.getValue());
		}
		
		System.out.println("-----------------------");
		
		//print using lambda expression
		companyMap.forEach((k,v) -> System.out.println("k = " + k + " v = " + v));

		// ----------------------------------------------------------
		
		//Convert HashMap keys into ArrayList:
		List<String> compNamesList = new ArrayList<String>(companyMap.keySet());
		System.out.println(compNamesList.size());
		for(String names : compNamesList) {
			System.out.println(names);
		}
		
		System.out.println("---------------------------");
		
		//Convert HashMap values into ArrayList"
		List<Integer> valuesList = new ArrayList<Integer>(companyMap.values());
		System.out.println(valuesList.size());
		for(Integer value : valuesList) {
			System.out.println(value);
		}
	}

}

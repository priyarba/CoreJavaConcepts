package DynamicArray_28;

import java.util.ArrayList;

public class ArrayListTest {

	public static void main(String[] args) {
		
		//List(Interface) -->ArrayList(class)
		//ArrayList maintains the order/ Index
		//In memory, by default java creates 10 virtual segments(Virtual capacity) for ArrayList
		//After the 10 vc are utilized, memory allocation for further use happens based on load factor
		//Load factor = pc/2 = 10/2 = 5(vc)
		
		ArrayList ar=new ArrayList();
		System.out.println(ar.size());//10 --vc=10; pc(physical capacity)=0
		
		ar.add(100);//1
		ar.add(200);//2
		
		System.out.println(ar.size());//2 -- vc=8; pc=2
		
		ar.add(300);//3
		ar.add(400);//4
		System.out.println(ar.size());//4 -- vc=6, pc=4
	}

}

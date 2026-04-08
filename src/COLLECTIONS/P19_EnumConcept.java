package COLLECTIONS;

import java.util.EnumSet;
import java.util.Iterator;

public class P19_EnumConcept {

	//Its not synchronized
	//Its high performance java collection member
	//Faster than HashSet
	//ALl the methods are implemented using bitwise arithmetic operations.
	
	enum Lang{
		JAVA, CSHARP, JAVASCRIPT, PYTHON, RUBY
	}
	
	
	public static void main(String[] args) {
		
		//create a new enum set using enum : allOf()
		EnumSet<Lang> langs = EnumSet.allOf(Lang.class);
		System.out.println(langs);	//[JAVA, CSHARP, JAVASCRIPT, PYTHON, RUBY]
		
		//empty EnumSet: noneOf()
		EnumSet<Lang> l = EnumSet.noneOf(Lang.class);
		System.out.println(l); // []
		
		//range(e1,e2): range()
		EnumSet<Lang> enumRange = EnumSet.range(Lang.JAVA, Lang.JAVASCRIPT);
		System.out.println(enumRange); //[JAVA, CSHARP, JAVASCRIPT]
		
		//of: creates a new set from existing set
		EnumSet<Lang> csharpEnum = EnumSet.of(Lang.CSHARP);
		System.out.println(csharpEnum); //[CSHARP]
		
		EnumSet<Lang> multipleEnum = EnumSet.of(Lang.JAVA, Lang.PYTHON);
		System.out.println(multipleEnum); // [JAVA, PYTHON]
		
		//add and addAll():
		EnumSet<Lang> lang1 = EnumSet.allOf(Lang.class);
		EnumSet<Lang> lang2 = EnumSet.noneOf(Lang.class);
		
		lang2.add(Lang.JAVASCRIPT);
		System.out.println(lang2); //[JAVASCRIPT]
		
		lang2.addAll(lang1);
		System.out.println(lang2); // [JAVA, CSHARP, JAVASCRIPT, PYTHON, RUBY]  m
		EnumSet<Lang> fullLang = EnumSet.allOf(Lang.class);
		
		Iterator it = fullLang.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		//remove() and removeAll() :
		EnumSet<Lang> newLang = EnumSet.allOf(Lang.class);
		System.out.println(newLang);
		
		boolean b = newLang.remove(Lang.CSHARP);
		System.out.println(b); // true
		System.out.println(newLang); //[JAVA, JAVASCRIPT, PYTHON, RUBY]
		
		boolean b1 = newLang.removeAll(newLang);
		System.out.println(b1); // true
		System.out.println(newLang); // []

		
		

	}

}

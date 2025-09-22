package Collections_ApnaCollege;

import java.util.HashSet;

public class HashSet_demo {
	
	    public static void main(String[] args) {
	       HashSet <String> set = new HashSet<>();
	        set.add("Raju");
	        set.add("Sham");
	        set.add("Babubhai");
	        set.add("Raju"); // Duplicate ignored

	        System.out.println("HashSet: " + set);  //method
	        System.out.println(set.clone());   // methods of hashset
	       if( set.contains("Raju"));
	       {System.out.println("true");
	    }
	}
}



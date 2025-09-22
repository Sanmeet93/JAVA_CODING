package Collections_ApnaCollege;

import java.util.HashMap;

public class Hashmapp {
	public static void main(String[] args) {
		HashMap<String, Integer> map = new HashMap<>();

		// Insertion (adding data)
		map.put("India", 120);
		map.put("China", 150);
		map.put("USA", 50);
		map.put("Russia", 100);

		System.out.println(map);
		map.put("Russia", 110);
		System.out.println(map); // if a key is already exist and we put it again then it will update its value
		System.out.println(map.get("USA"));
	System.out.println(map.get("SA"));
	
	if(map.containsKey("China")) {System.out.println("china is present");
	
	}
	else
	System.out.println(("china is not present"))   ;
}
}

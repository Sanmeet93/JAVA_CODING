package Collections_ApnaCollege;

import java.util.LinkedList;



public class LinkedListDemo {// Creating ArrayList
	public static void main(String[] args) {
		
        LinkedList <String>fruits =new LinkedList<>();
        
		//LinkedList <Integer>=new LinkedList<>();
		//LinkedList<String> fruits = new LinkedList<>();
		// ArrayList<String> fruits = new ArrayList<String>(); // another way to declare Arraylist
		 // ArrayList<Integer> list1 = new ArrayList<>(); //integer type arraylist
		// ArrayList<Boolean> list2 = new ArrayList<>(); //boolean type arraylist
		
        // Adding elements in list with add method
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Mango");
		fruits.add("Orange");
		System.out.println("1st arraylist" + fruits);
		
		fruits.addFirst("Strawberry");
		fruits.addLast("Chilly");

		System.out.println("After addition" + fruits);
		System.out.println(fruits);
		System.out.println(fruits.size());
		

		System.out.println("After using for loop");
		for (int i = 0; i < fruits.size(); i++) {
			System.out.print(fruits.get(i) + " ");
		}

	}
}

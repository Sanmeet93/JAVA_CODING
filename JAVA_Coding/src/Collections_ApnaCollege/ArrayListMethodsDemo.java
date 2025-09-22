package Collections_ApnaCollege;

import java.util.ArrayList;

public class ArrayListMethodsDemo {
	public static void main(String[] args) {
		// Creating ArrayList
		ArrayList<String> fruits = new ArrayList<>();

		// 1. add(E e) - Add element
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Mango");
		
		System.out.println("After add(E e): " + fruits);

		// 2. add(int index, E e) - Add at specific index
		fruits.add(1, "Orange");
		System.out.println("After add(index, e): " + fruits);

		// 3. get(int index) - Retrieve element
		String fruit = fruits.get(2);
		System.out.println("Element at index 2: " + fruit);

		// 4. set(int index, E e) - Replace element
		fruits.set(2, "Grapes");
		System.out.println("After set(index, e): " + fruits);

		// 5. remove(int index) - Remove by index
		fruits.remove(1);
		System.out.println("After remove(index): " + fruits);

		// 6. remove(Object o) - Remove by value
		fruits.remove("Apple");
		System.out.println("After remove(object): " + fruits);

		// 7. size() - Get size of list
		System.out.println("Size of ArrayList: " + fruits.size());

		// 8. contains(Object o) - Check existence
		System.out.println("Contains Mango? " + fruits.contains("Mango"));
		System.out.println("Contains Grapes? " + fruits.contains("Grapes"));

		// 9. isEmpty() - Check if empty
		System.out.println("Is ArrayList empty? " + fruits.isEmpty());

		// 10. clear() - Remove all elements
//		fruits.clear();
//		System.out.println("After clear(): " + fruits);
//		System.out.println("Is ArrayList empty now? " + fruits.isEmpty());
		
		
		for(int i=0;i<fruits.size();i++) {
			System.out.print(fruits.get(i));
		}
		//System.out.println(fruits);
	}
}

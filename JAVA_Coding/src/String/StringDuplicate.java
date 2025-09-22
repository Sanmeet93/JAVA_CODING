package String;

public class StringDuplicate {
	public static void main(String[] args) {  // find out duplicate elements from string
		
		String s = "sanmeetkumar mohan bansode";

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);

			if (s.indexOf(ch) != i) { // if not first occurrence
				System.out.println(ch);
			}
		}
	}
}

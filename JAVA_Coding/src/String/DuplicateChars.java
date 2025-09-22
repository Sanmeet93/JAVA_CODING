package String;

public class DuplicateChars {
	public static void main(String[] args) {
		String s = "sanmeet mohan bansode";
		s = s.replace(" ", ""); // remove spaces

		char[] chars = s.toCharArray();

		System.out.println("Duplicate characters:");
		
		for (int i = 0; i < chars.length; i++) {
			int count = 1;
			if (chars[i] == '0')
				continue; // skip already counted chars

			for (int j = i + 1; j < chars.length; j++) {
				if (chars[i] == chars[j]) {
					count++;
					chars[j] = '0'; // mark as counted
				}
			}

			if (count > 1) {
				System.out.println(chars[i] + " → " + count + " times");
			}
		}
	}
}

package String;

public class ReverseWords_method {
	public static void main(String[] args) {
		
		String s = "sanmeet mohan bansode";  //output= bansode mohan sanmeet

		// Split the string into words
		String[] words = s.split(" ");

		// Reverse and print
		for (int i = words.length - 1; i >= 0; i--) {
			System.out.print(words[i]);
			if (i != 0) {
				System.out.print(" ");
			}
		}
	}
}

package String;

public class ReverseWords {
	public static void main(String[] args) { // interview Question

		String s = "sanmeet mohan bansode"; // output="bansode mohan sanmeet"

		// Split the string into words
		String[] words = s.split(" ");
		// Reverse the array of words
		String reversed = "";
		for (int i = words.length - 1; i >= 0; i--) {
			reversed += words[i] + " ";
		}
		// Trim extra space and print
		System.out.println(reversed.trim());
	}
}

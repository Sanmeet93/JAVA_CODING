package String;

public class ReverseString1 {

	public static void main(String[] args) {

		String s = "SANMITKUMAR";  // output= RAMUKTIMNAS

		for (int i = s.length() - 1; i >= 0; i--) {

			System.out.print(s.charAt(i));

		}
	}
}

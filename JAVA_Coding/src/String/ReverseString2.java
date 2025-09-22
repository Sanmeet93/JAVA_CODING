package String;

public class ReverseString2 {
	public static void main(String[] args) { // Reverse string programme method 2

		String a = "AARYANSH";

		String rev = "";

		for (int i = a.length() - 1; i >= 0; i--)

		{
			rev = rev + a.charAt(i);
		}

		System.out.println(rev);

	}
}

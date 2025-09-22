package String;

public class StringMethods {

	public static void main(String[] args) {
		String str1 = "SANMEET ATUL";

		String str2 = new String("RAM LAKHAN");

		String str3 = "sanmeet  atul";

		System.out.println(str1.length()); // to find length of string
		System.out.println(str1.charAt(5)); // get character of index
		System.out.println(str1.concat(str2)); // to join two string
		System.out.println(str1.concat(str3)); 
		System.out.println(str1.replace("S", "D")); // to replace characters of string with new character
		System.out.println(str1.toLowerCase()); // to convert given string in lowercase
		System.out.println(str3.toUpperCase()); // to convert given string in uppercase

		System.out.println(str1.charAt(0));  //to find character at 0 place
	}
}

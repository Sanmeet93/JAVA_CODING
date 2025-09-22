package YoutubeMK;

public class ReturnExample {

	// Method to add two numbers and return the result
	public static int add(int a, int b) {
		return a + b; // Returning the sum
	}

	// Main method to run the program
	public static void main(String[] args) {
		int num1 = 10;
		int num2 = 20;

		// Call the add method and store the result
		int result = add(num1, num2);
		
		// Print the result
		System.out.println("The sum is: " + result);
		
	}
}

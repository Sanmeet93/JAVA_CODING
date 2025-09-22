package YoutubeMK;

import java.util.Scanner;

public class LoginClass implements LoginPage {
	String user;
	String pass;

	public void input() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter UserName:");
		user = sc.nextLine();

		System.out.println("Enter Password:");
		pass = sc.nextLine();

	}

	public void output() {
		System.out.println("Login Success");
	}

	public static void main(String[] args) {

		LoginClass lp = new LoginClass();
		lp.input();
		lp.output();

	}

}

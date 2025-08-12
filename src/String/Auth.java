package String;

import java.util.Scanner;

public class Auth {

	public static void main(String[] args) {
		
		
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a  your Username");
		
		String name = sc.next();
     System.out.println("Enter a  your Password");
		
		String password = sc.nextLine();
		System.out.print(name.contentEquals(password));
		
		
		
		
	}

}

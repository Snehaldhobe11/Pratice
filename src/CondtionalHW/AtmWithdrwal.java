package CondtionalHW;

import java.util.Scanner;

public class AtmWithdrwal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a name : ");
		String name =  sc.nextLine() ;
		
		System.out.println("print a name: " + name);

		System.out.println("Enter a Amount : ");
		int amount =  sc.nextInt() ;
		if(amount>0) {
			
			
			System.out.println("Amount credited successfully");
			
		}
		else {
			System.out.println("Invalid Amount ");
			
		}
		System.out.println("print a amount " + amount);
   
	}

}

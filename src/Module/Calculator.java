package Module;

import java.util.Scanner;

public class Calculator {
public static void main(String[] args) {
	
	 
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a value of a:");
	int a = sc.nextInt();
	System.out.println("Enter a value of a:" + a);
	
	System.out.println("Enter a value of b:");
	int b = sc.nextInt();
	System.out.println("Enter a value of b:" + b);
	
	Calculator c = new Calculator();
	c.printSum(a,b);
	c.printSub(a, b);
	c.printMul(a,b);
	c.printDiv(a,b);
}
	
	public void printSum(int a,int b) {
		int sum = a+b;
		System.out.println("Addtion is ======= :");
		
		System.out.println("Addtion is :" + sum);
	
	
}
	public void printSub(int a,int b) {
		int sub = a-b;
		System.out.println("Subtraction is ======= :");

		System.out.println("subtraction is :" +sub);
	}
	public void printMul(int a ,int b) {
		int mul = a*b;
		System.out.println("Multipication  is ======= :");

		System.out.println("Multi is: "+mul);
	}
	public void printDiv(int a ,int b) {
		int div =a/b;
		System.out.println("Divide is ======= :");

		System.out.println("Div is:"+div);
	}
}

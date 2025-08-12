package Recursion;

public class Rec {
	public static void printCount(int number) {
		if(number>=50) {
			System.out.println(number);
			printCount(number-1);
		}
	}

	public static void main(String[] args) {
		printCount(70);
		
		// TODO Auto-generated method stub

	}

}

package Statickeyword;

public class Animal {
	
	static {
		System.out.println("Static Block");
	}

	static {
		System.out.println("Static Block--1");
	}
	
	
	static int age =23; // static variable
public static void printName() { // static Method
		 
 System.out.println("Tiger");
		 }


static {
	System.out.println("Static Block--2");
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
      System.out.println(Animal.age);
      Animal.printName();
	}

}

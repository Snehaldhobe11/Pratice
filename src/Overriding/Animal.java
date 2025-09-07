package Overriding;

public class Animal {
	int num =12;
	//Must in IS-A relationship
	//Method signature exctaly
	
	public Animal() {
		this(20);//it should be first line
	}
	
	public Animal(int a) {
		System.out.println("a in constructor is: " + a);	
	}
	
	public void printName() {
		System.out.println("Parent class-Snehal");
		
	}
	public void printColor() {
		System.out.println("White");
		
	}
	
	public void printDetails() {
		System.out.println("Details");
		System.out.println(this.num);
		this.printName();
		this.printColor();
	}

	
	
}

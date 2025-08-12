package Statickeyword;

public class StaticEx {
   
	static int age = 25; //Static varaible
	
	static {
	System.out.println("Static Block");	 // static block
		
	}
	
	public StaticEx() {    // constructor
		System.out.println("Constructor");		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(StaticEx.age);
	}

}

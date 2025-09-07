package Inheritance;

public class Tiger extends Animal {
	public Tiger() {
		System.out.println("Constructor Tiger- child class");
	}

	@Override
	public void printName() {
		// TODO Auto-generated method stub
		
		System.out.println("Tiger");
	}

	@Override
	public void printAge() {
		// TODO Auto-generated method stub
		
		System.out.println("12");
	}
	public void printColour() {
		System.out.println("yelloe black stripped");	
	}
	
	//varaible
	int b=23;
	int a =100;

}

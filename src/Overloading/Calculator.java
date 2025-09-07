package Overloading;

public class Calculator {
	
     // Method should be same but paramter should be different
	//datatype should be diffrent(int string)(string.id)
	//constructor overload is possible 
	//static method can be possible in same class
	public  void addtion(int a ,int b) {
		int sum = a+b;
		System.out.println("Sum od two num :" + sum);	
		}
	
	public  void addtion(int a,int b,int c) {
		int sum = a+b+c;
		System.out.println("Sum of three number:"+ sum);
		
	}
	
	// different seqence of parameter
	public void printDetails(int a,String name) {
		System.out.println("Snehal");
	}
	public void printDetails(String name,int id) {
		System.out.println("Snehal");
	}
	
	//constructor overloaded
	public Calculator() {
		System.out.println("====");
	}
	
	public Calculator(int a,int b) {
		int sum = a+b;
		System.out.println("Sum od two num :" + sum);	
	}
	
	//static method
	
	public static  void substraction(int a ,int b) {
		int sub = a-b;
		System.out.println("Sum od two num :" + sub);	
		}
	
	public  void substarction(int a,int b,int c) {
		int sub = a-b-c;
		System.out.println("Sum of three number:"+ sub);
		
	}
	
	
	
	
	
	
	
	
	
}

package Conditionalstatement;

import java.util.Scanner;

import Module.Calculator;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int science = 98;
		int math =70;
		int english = 45;
		
			
		int totalmarks = math + science + english;
		
			if(science> 90 && math >75 &&english> 50 ) {
				
				if(totalmarks >= 160) {
		
		if(science> 90 && math >75 &&english> 50 ) {
			
			System.out.println("");	
			if(science> 90) {
				System.out.println("your grade is A because your marks is abobe 90");
			}
			if( math >60) {
				System.out.println("your grade is B because your marks is abobe 60");
			}
			if(english> 40) {
				System.out.println("your grade is C because your marks is abobe 45");
			}
			
			else {
				System.out.println("Fail");
			}
			}
		}
		
			}
	}
}
	



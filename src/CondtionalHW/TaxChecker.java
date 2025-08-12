package CondtionalHW;

import java.util.Scanner;

public class TaxChecker {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a  your Tax slabs");
		
		Float input = sc.nextFloat();
		
		if(input<2.5) {
			System.out.println("No Tax beacuse your Tax is less than 2.5L  ");
			
			}
		
		else if (input<=2.5 && input<=5L){
			System.out.println("your Tax Slab is: 5% beacuse your slabs in between 2.5L-5L");	
			
		}
		else if (input<=5L && input<=10L){
			System.out.println("your Tax Slab is: 20% beacuse your slabs in between 5L-10L");	
			
		}
		
		else if (input<=10L){
			System.out.println("your Tax Slab is: 30% beacuse your slabs in between 10L");	
			
		}	
		else {
			System.out.println("your are not egliable for Tax Payer");	
		}
	}

}

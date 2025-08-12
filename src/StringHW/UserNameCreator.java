package StringHW;

import java.util.Scanner;

public class UserNameCreator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub using scanner == name,lastname.year of birth
		
		System.out.println("Enter a Name:");
		Scanner sc = new Scanner(System.in);
		String  name = sc.next();
		
		System.out.println("Enter a LastName:");
		Scanner sc1 = new Scanner(System.in);
		String  LastName = sc.next();
		System.out.println("Enter a DateOFBirth:");
		Scanner sc2 = new Scanner(System.in);
		int DateOfBirth  = sc.nextInt();
		System.out.println(name.substring(1,4));
		System.out.println(LastName.substring(3,5)); 
	
				
			
	
	    
	
	System.out.println(name.concat(LastName)); 
 
 }
 }

	



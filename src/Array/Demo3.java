package Array;

import java.util.Scanner;

public class Demo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student s = new Student();
		 s.setId(101);
		 s.setName("Snehal");
		 s.setCity("Pune");
		 s.setAge(20);
		 
		 Student s1 = new Student();
		 s1.setId(102);
		 s1.setName("Narendra");
		 s1.setCity("Mumbai");
		 s1.setAge(25);
		 
		 Student s2 = new Student();
		 s2.setId(103);
		 s2.setName("Sneha");
		 s2.setCity("Chennai");
		 s2.setAge(25);
		 
		 Student s3 = new Student();
		 s3.setId(104);
		 s3.setName("Sneh");
		 s3.setCity("Banglore");
		 s3.setAge(25);
		 
		 
		 Student[] studentArray = {s,s1,s2,s3};
		// studentArray[1]=s3;
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter a city : ") ;
		 String city = sc.nextLine();
		 
		 
		 
		 for(int i =0 ;i< studentArray.length;i++) {
			  
			 if(studentArray[i].getCity().equals(city)) {
				
				 
			 
			System.out.println(studentArray[i].getId()) ;
			System.out.println(studentArray[i].getName()) ;
			System.out.println(studentArray[i].getCity()) ;
			
			//Find a student 
			 }
			
			
			
			
			
		 }
		 

	}

}

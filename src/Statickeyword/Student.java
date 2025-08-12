package Statickeyword;

public class Student {
	 int id;
	 String name;
	static String college= "I-rise";
	
	
	public void getDetails(int id, String name ) {
		this.id = id;
		this.name = name;
		

		
	System.out.println("ID :" + id);
	System.out.println("Name :" + name);	
	System.out.println("College :" + college);	
		}
	
	
	
	
	
	
	
	public static void main(String[] args) {
		
		Student s = new Student();
		s.getDetails(1, "Snehal");
		s.getDetails(2, "Shruti");
		s.getDetails(3, "bhagya");
		
		
		
		
	}

}

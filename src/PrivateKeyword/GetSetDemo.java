package PrivateKeyword;

public class GetSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrivateGetSetMeth s = new PrivateGetSetMeth();
		s.setName("Tiger");
		
		//here we print our values
		System.out.println(s.getName());
		
		Demo demo = new Demo();
		demo.setId(11);
		demo.setName("Snehal");
		demo.setTeamName();
		
		System.out.println(demo.getId());	
		System.out.println(demo.getName());	
		System.out.println(demo.getName());	
	}

}

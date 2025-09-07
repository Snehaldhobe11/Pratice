package AbstractClass;

public class Demo {

	public static void main(String[] args) {
		String value = "HR";
		
		Employee e;
		if(value.equalsIgnoreCase("HR")) {
			e= new Manager();
			e.printsalary();
		}
		else {
			e= new HR();
			e.printsalary();
		}
		
		String post =  "Manager";
		Employee e1;
		if(post.equalsIgnoreCase("Senior")) {
			e1= new Manager();
			e1.printpostion();
		}
		else {
			e1 = new HR();
			e1.printpostion();
		}
		
	}

}

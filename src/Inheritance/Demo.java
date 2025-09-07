package Inheritance;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          Animal a = new Animal();// parent object// method hunting for ref class
          a.printName();
          a.printAge(); 
          
          Tiger t = new Tiger();//Child object
          a.hashCode();
          a.printName();
          a.printAge();
          //for varaible object//variable hunting for ref class
          System.out.println(t.a);
          System.out.println(t.b);
          
          Animal aa  = new Tiger();//Parent- child object ,classload Animal and method load in tiger beacuse we write tiger constructor
          aa.printAge();
          aa.printName();
          System.out.println(aa.d);
          System.out.println(aa.a);
          
      
          
          
	}

}

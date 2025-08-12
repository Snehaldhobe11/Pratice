package String;

public class LiteralsStringScp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         String s = "Snehal";//literals =scp
         String s1 = "Snehal";
         String s2 = "Dhobe";
         System.out.println(s.equals(s1));// verify contains
         System.out.println(s==s1);
         System.out.println(s1==s2);// verifying memory address
         String a = new String("snehal"); // Using new keyword =heap
         String a1 = new String("snehal");
         System.out.println(a.equals(a1));// True - because the verify contains
         System.out.println(a==a1);// False - because the memory is different
	}

}

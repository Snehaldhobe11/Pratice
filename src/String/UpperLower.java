package String;

public class UpperLower {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "snehal";
		System.out.println(System.identityHashCode(s));
		
		s = s.toUpperCase();
		System.out.println(System.identityHashCode(s));
		
		s= s.toLowerCase();
		System.out.println(System.identityHashCode(s));
		
		System.out.println(s);
		}

}

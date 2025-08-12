package String;

public class TrickyString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "snehal"; //orginal string
		String s1 = "snehal";
		//s==s1    s.eqauls(s1) both are contains are same =true
		System.out.println(System.identityHashCode(s));
		System.out.println(System.identityHashCode(s1));
		System.out.println(s==s1); 
		System.out.println(s.equals(s1));
		
		s = s.toUpperCase(); //manipulated string [when  same(s,s) string manipulated that time it will return true]
		                                        //[when  different(S,s)  string manipulated that time it will return true]
		s1 = s.toUpperCase();
		s1 = s1.toUpperCase(); //false  s1 = s.toUpperCase(); //True 
		
		//s==s1 =false    
		//s.eqauls(s1)  = true 
		System.out.println(System.identityHashCode(s));
		System.out.println(System.identityHashCode(s1));
		System.out.println(s==s1);
		System.out.println(s.equals(s1));
	}

}

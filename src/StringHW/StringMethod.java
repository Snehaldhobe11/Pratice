package StringHW;

public class StringMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = " Snehal dhobe " ;
		System.out.println(str.trim()); // Remove space 
		System.out.println(str.equalsIgnoreCase("Snehaldhobe"));//
		System.out.println(str.toUpperCase()); // Convert upper to lower
		System.out.println(str.toLowerCase()); // Convert lower to upper
		System.out.println("Snehal".concat("dhobe"));// join to string
		System.out.println(str.replace('S','k')); // replace char 
		System.out.println(str.lastIndexOf("e")); // return length last index
		System.out.println(str.indexOf('e'));// return of first index value
		System.out.println(str.isEmpty());// return boolean value- true/false
		System.out.println("snehal".compareTo("dhobe"));
		System.out.println("Hello".equals(new String("snehal")));// equals method verifying data(contains)
		System.out.println(str.repeat(3));// return string 3 times
		System.out.println(str.split("snehal", 3));
		System.out.println(str.startsWith(" Snehal dhobe"));// calculate starting length & case sensitive
		System.out.println(str.split("snehal"));
		
		
		}

}
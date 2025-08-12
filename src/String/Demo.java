package String;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          String s = "Snehal dhobe";
          System.out.println(s.length());
          System.out.println(s.charAt(3));
          System.out.println(s.toUpperCase());
          System.out.println(s.toLowerCase());
          System.out.println(s.trim());
          char c = s.charAt(2);
          System.out.println(c);
          System.out.println(s.concat("pune"));
          System.out.println(s.startsWith("S"));
          System.out.println(s.endsWith("e"));
          System.out.println(s.contains("Kiran"));
          
          int i = s.indexOf('E');
          System.out.println(i);
          System.out.println(s.isEmpty());
          }

}
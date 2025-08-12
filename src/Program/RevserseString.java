package Program;

public class RevserseString {
	public static void main(String[] args) {
String S1 = "Snehaldhobe";
String Rev = "" ;

for(int i =S1.length()-1;i>=0;i--) {
	Rev = Rev + S1.charAt(i);
	
}
System.out.println("Print revserse string :" + Rev);
}
}

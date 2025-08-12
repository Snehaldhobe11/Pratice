package StringHW;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str = "Snehaldhobe";
String  Rev = "";
for(int i=str.length()-1;i>=0;i--) {
	Rev = Rev + str.charAt(i);
}
System.out.println(Rev);
	}

}

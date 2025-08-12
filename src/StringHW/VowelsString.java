package StringHW;

public class VowelsString {

	public static void main(String[] args) {
		
		
			 int count = 0, consonants = 0;
	           String s1 = "welcome to tutorialspoint";

	           for (int i = 0 ; i < s1.length(); i++) {
	              char ch = s1.charAt(i);
	              if(ch == 'a'|| ch == 'e'|| ch == 'i' ||ch == 'o' ||ch == 'u'|| ch == 'A'|| ch == 'E'||
	            		  ch == 'I'|| ch == 'O'|| ch == 'U') {
	                 count ++;
	                  
	              }
	               
	           }
	           System.out.println("Number of vowels in the given sentence: " + count);	
	}

}

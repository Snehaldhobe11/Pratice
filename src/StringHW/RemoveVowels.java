package StringHW;

public class RemoveVowels {

	public static void main(String[] args) {
		
           int count =0;
           String day = "Monday ";

           for (int i = 0 ; i < day.length(); i++) {
              
 if(day.charAt(i) !='a' && day.charAt(i) != 'o' && day.charAt(i) != 'i' && day.charAt(i) != 'e' && day.charAt(i) != 'u'
		&& day.charAt(i) !='A' && day.charAt(i) != 'O' && day.charAt(i) != 'I' && day.charAt(i) != 'E' && day.charAt(i) != 'U') {
	 
	    count ++;
	 
                
           }
 System.out.println("Number of vowels in the given sentence: " + day.charAt(i) );
 //System.out.println( count );

	}
	}
	}


package ForLoopsHW;

public class ReverseNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 1234, reverse =0 , rem;
 for(;number !=0 ; number  = number/10) {
	 rem = number%10;
	 reverse = reverse * 10 +rem;
	 
 }
 System.out.println(reverse);
	}

}

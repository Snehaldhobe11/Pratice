package DoWhileHw;

public class ReverseNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 int number =456,reverse = 0 ,rem;
 
 while(number !=0) {
	 rem = number %10;
	 reverse  = reverse *10 + rem;
	 number /= 10;
 }
 System.out.println(reverse);
	}

}

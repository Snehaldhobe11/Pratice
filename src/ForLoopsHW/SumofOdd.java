package ForLoopsHW;

public class SumofOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int oddsum=0;
		for(int a =1; a<=5 ;a++) {
			if(a%2==0) {
			 oddsum = oddsum + a;
			System.out.println(oddsum);
			}
		}
	}

}

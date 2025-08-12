package ForLoopsHW;

public class SumofEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int total =0;
		for(int a =1; a<=10 ;a++) {
			
			if(a%2==0) {
				 total = total + a;
			}
			System.out.println(total);
			
		}
	}

}

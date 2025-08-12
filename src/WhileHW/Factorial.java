package WhileHW;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int  a = 1;
		long factorial = 1;
		while(a <= 5)
		{
		    factorial *= a;
		    a++;
		}
		System.out.println( factorial);
	}

}

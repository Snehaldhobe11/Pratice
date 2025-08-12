package ForLoopsHW;

public class Factoral {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 5;
        long factorial = 1;
        for(int a = 1; a <= num; ++a)
        {
            // factorial = factorial * i;
            factorial *= a;
        }
        System.out.println(factorial);
	}

}

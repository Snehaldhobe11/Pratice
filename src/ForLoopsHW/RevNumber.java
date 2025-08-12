package ForLoopsHW;

public class RevNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num =121,a;
      for( a =1;a<=num;a++) {
    	  num = num %10;
    	  num = (num * 10) + num;
      }
      System.out.println(num);
	}

}

package DoWhileHw;

import java.util.Scanner;

public class SquareNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a number:");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
    for(int a=1;a<=num;a++) 
    {
    	int sqr =a*a;
    	System.out.println(sqr);
    }
	}

}

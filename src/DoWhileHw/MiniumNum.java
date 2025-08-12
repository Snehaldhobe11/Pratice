package DoWhileHw;

import java.util.Scanner;

public class MiniumNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n ,rem,c=0;
		 System.out.println("Enter a number :");
		 Scanner sc  = new Scanner(System.in);
		 n = sc.nextInt();
		 while(n!=0) {
			 rem = n %10;
			 if(rem<c)
				 c = rem;
			 n = n/10;
		 }
		 System.out.println(c);
		 

	}

}

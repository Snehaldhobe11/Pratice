package DoWhileHw;

import java.util.Scanner;

public class PrintRevNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a number:");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int a =10;
        
        do {
       	 System.out.println(a);   
       	 a--;
       	 }
        while(a>=1);
        
	
	}

}

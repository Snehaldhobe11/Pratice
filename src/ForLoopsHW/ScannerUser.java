package ForLoopsHW;

import java.util.Scanner;

public class ScannerUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("Enter a num :");
		   Scanner sc = new Scanner(System.in);
		   int b = sc.nextInt();	
   for(int a =1;a<=10;a++) {
	   
	  
	   System.out.println(a*b);
	   
   }
   System.out.println("================");
   System.out.println("Enter a num :");
   Scanner sc1 = new Scanner(System.in);
   int c = sc1.nextInt();	
for(int a =10;a>=1;a--) {


System.out.println(a*c);

}
   
	}

}

package SeriesHw;

import java.util.Scanner;

public class FibonnaciSeries {

	public static void main(String[] args) {
		
 
        System.out.println("Enter no. of  series: ");
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
 
       
        int element = 1;
        System.out.print("Series: ");
        for (int i = 0; i < 4; i++) {
 
         
            element = element * 2;
 
           
            System.out.print(element + ", ");
        }
	}

}

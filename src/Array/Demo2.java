package Array;

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int[] arr = {11,22,33,44,55};
       System.out.println(arr[2]);	
       
       System.out.println("=========hetergenous array=======");	
       //hetergenous array
       	Object[] hetergenous= {11,22,"ss",false,33.22};
       	System.out.println(hetergenous[2]);	
       	
        int[] rollon = {11,22,33,44,55};
        
        for(int i=0;i<rollon.length;i++) {
        	 System.out.println(rollon[i]);	
       }
        
        System.out.println("=========Rev Num=======");	
        
   int[] rev = {11,22,33,44,55};
        
        for(int i=rev.length-1;i>=0;i--) {
        	
        	if(i%2==0) {
        		System.out.println(rev);
        	}
        	 System.out.println(rev[i]);	
        }
        	
       	
       }

}

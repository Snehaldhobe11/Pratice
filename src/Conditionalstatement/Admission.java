package Conditionalstatement;

public class Admission {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int math = 51;
		int science = 49;
		int english = 15;
		int age =16;
		
		int totalmarks = math + science + english;
		
		if(age<17) 
		{
			if(math>50 && science >50 && english >50) {
				
				if(totalmarks >= 160) {
					System.out.println("eligible for addmission");
				}
				else {
					System.out.println("not eligible for addmission due to total marks less than 160");
					
				 }
			}
				
			else {
				System.out.println("not eligible for addmission beacuse of one of subject total marks less than 50 :" );
				if(math < 50) {
					System.out.println(" math because of less than 50 marks");
				}
				if(science <50) {
					System.out.println("science because of less than 50 marks");
				}
				if(english< 50) {
					System.out.println("english because of less than 50 marks");
				}
			}
		}
		
			else {
				System.out.println("not eligible for addimission for age less than 17 ");
			
			}
		}
				
		}
		

	




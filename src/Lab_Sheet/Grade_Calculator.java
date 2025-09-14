package Lab_Sheet;
  import java.util.*;
public class Grade_Calculator {
	public static void calculaeGrade(int [] marks) {
		int total=0;
		for(int i=0; i<marks.length; i++) {
			total+=marks[i];
		}
		double Average=total/marks.length;
		char grade=0;
		
		if(Average>=90) {
			grade = 'A';
		}else if(Average>=75) {
			grade = 'B';
		}
		else if(Average>=60) {
			grade = 'C';
		}else if(Average>=40) {
			grade = 'D';
		
		}	else  {
		     System.out.println("Fail");;
			}
		
			
		System.out.println("Total:"+total);
		System.out.println("Average: "+Average);
		System.out.println("Grade: "+ grade);
	
	}
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		 System.out.print("Enter Size: ");  
		int size=sc.nextInt();
		int marks[]=new int[size];
		 for(int i=0; i<marks.length; i++) {
	    	  System.out.print("Enter marks"+(i+1)+": ");
	    	  marks[i]=sc.nextInt();
		}
		 calculaeGrade( marks);

}
}

package Method_Question;
  import java.util.*;
public class Student_information {
	static  void displayInfo( String name, int age, String grade) {
		  
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Grade: "+grade);
		
	}

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Name: ");
		String name =sc.next();
		
		System.out.print("Enter age: ");
		int age =sc.nextInt();
		
		System.out.print("Enter Grade: ");
		String grade =sc.next();
		
		
//		Student_information obj=new Student_information();
		displayInfo(name, age, grade);
		 
		
	
		

	}

}

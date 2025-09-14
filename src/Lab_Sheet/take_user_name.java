package Lab_Sheet;
import java.util.*;
public class take_user_name {
	 
	public static void display(String name, int age) {
	if(age<120 && name.length()<50) {
		System.out.print("Hello "+name+", You are "+age+" Years old.");
	}else{
		System.out.print("Invalid User:");
	}
		
	}

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter Your name: ");
		String name=sc.nextLine();
		System.out.print("Enter Your Age: ");
	      int age=sc.nextInt();
	      display( name,  age);
	}

}

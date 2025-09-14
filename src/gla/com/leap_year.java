package gla.com;
import java.util.*;
public class leap_year {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Days: ");
		int days=sc.nextInt();
//		switch(days) {
//		case 1:
//			System.out.println("Monday");
//			break;
//		case 2:
//			System.out.println("tues");
//			break;
//		case 3:
//			System.out.println("wes");
//			break;
//		case 4:
//			System.out.println("tues");
//			break;
//		case 5:
//			System.out.println("f");
//			break;
//		case 6:
//			System.out.println("stu");
//			break;
//		case 0:
//			System.out.println("sun");
//		
//		}
		
		
		
		int age=sc.nextInt();
		if(year % 400 ==0 ) || (year % 4  ==0  && year % 100==0){
			System.out.print(": ");
		}

		
		
}
}
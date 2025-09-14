package Lab_Sheet;
import java.util.*;
public class Even_Odd {
	public static void ChekOddEven(int num) {
		if(num % 2==0) {
			System.out.print("Number Is Even:");
		}else {
			 System.out.print("Number is Odd");
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Chek number: ");
		int num=sc.nextInt();
		 ChekOddEven( num);

	}

}

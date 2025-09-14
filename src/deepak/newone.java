package deepak;
import java.util.Scanner;
public class newone {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter first number ");
		int num1=sc.nextInt();
		System.out.print("enter second number ");
		int num2=sc.nextInt();
		System.out.print("enter third number ");
		int num3=sc.nextInt();
		System.out.print("enter fourth number ");
		int num4=sc.nextInt();
		int sum=num1+num2+num3+num4;
		System.out.println("num1+num2+num3+num4= "+ sum);
		
		int sub=num1-num2-num3-num4;
		System.out.println("num1-num2-num3-num4= "+ sub);
		
		int mul=num1*num2*num3*num4;
		System.out.println("num1*num2*num3*num4= "+ mul);
		
		
		int div=num1/num2/num3/num4;
		System.out.println("num1/num2/num3/num4= "+ div);
//		// TODO Auto-generated method stub

	}

}

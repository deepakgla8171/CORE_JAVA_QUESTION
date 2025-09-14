package loop_Question;

import java.util.Scanner;

public class First_Last_Digit {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num=sc.nextInt();
		int temp=num;
		int last=temp%10;
		int sum=0;
		
		System.out.println("Last Digit: "+last);
		while(num>10) {
			num=num/10;
			
		}
		System.out.println("First Digit: "+num);
		
       sum=num+last;
       System.out.println("sum "+sum);
       System.out.println("Before Swap: "+num+" "+last);
       
       temp=num;
       num=last;
       last=temp;
       System.out.print("Swap: "+num+" "+last);
	}

}

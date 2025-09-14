package gla.com;
import java.util.*;
public class calculator_switch {

	public static void main(String[] args) {
		int num1,num2, result;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number1: ");
		num1=sc.nextInt();
		
		System.out.print("Enter Number2: ");
		num2=sc.nextInt();
		System.out.print("Enter Opertion +,-,*,/,%: ");
		 String opertion=sc.next();
		switch(opertion) {
		case "+": 
		result=num1+num2;
		System.out.print(result);
		}

	}

}

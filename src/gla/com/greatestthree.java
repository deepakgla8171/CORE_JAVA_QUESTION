package gla.com;
import java.util.*;
public class greatestthree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1,num2,num3;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter num1: ");
        num1=sc.nextInt();
        System.out.print("Enter num2: ");
        num2=sc.nextInt();
        System.out.print("Enter num3: ");
        num3=sc.nextInt();
        if(num1>num2 && num1>num3) {
        	System.out.print("Greater than num1:");
        }
        else if(num2>num1 &&num2>num3) {
        	System.out.print("Greater than num2:");
        	
        }
        else {
        	System.out.print("Greater than num3");
        }
        	
        
	}

}

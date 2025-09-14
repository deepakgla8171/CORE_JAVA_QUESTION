package imponacte_Qustion_5;
   import java.util.*;
public class Armstrong_question {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Any Number: ");
        int num=sc.nextInt();
        int original=num;
        int temp=num;
        int digits=0;
        while(temp>0) {
        	digits++;
        	temp/=10;
        }
        int sum=0;
        temp=num;
        while(temp>0) {
        	int digit=temp%10;
        	int power=1;
        	for(int i=0; i<digits; i++) {
        		power*=digit;
        	}
        	sum+=power;
        	temp/=10;
        }
        if(sum == original) {
        	System.out.print(original+" Number is Armstrong");
        }else {
        	System.out.print(original+" Number is Not Armstrong");
        }
	}

}

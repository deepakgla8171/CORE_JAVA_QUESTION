package imponacte_Qustion_5;
   import java.util.*;
public class PrimeChek {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Any Number: ");
		int num=sc.nextInt();
		boolean prime=true;
		if(num<=1) {
		prime= false;
		}else {
			for(int i=2; i<num; i++) {
				if(num % i==0) {
					prime=false;
					break;
				}
			}
		}
		for(int j=2; j<num; j++) {
			if(prime==true) {
				  System.out.print(j+" yes Prime");
				  break;
			  }else {
				  System.out.print(j+" No Prime");
			  }
		}
	  
		

	}

}

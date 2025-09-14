package statementquestion;
import java.util.Scanner;
public class Atm_core {
public static void main(String[]agrs) {
	int bal=2000;
	int newbal=0;
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter Your pin: ");
	int pin=sc.nextInt();
	int Atmpin=8171;
	
	if(pin  != Atmpin) {
		System.out.println("incorrect pin");
	}
	
	
	
	
	System.out.println("ATM MENU: ");
    System.out.println("1. Chek Balnce:");
	System.out.println("2. Deposit");
	System.out.println("3. withdral");
	System.out.println("4. Exit");
	
	System.out.print("Enter Your Choise: " );
	int option=sc.nextInt();
	 
	switch(option) {
	case 1:
		System.out.println("Your balnce: "+bal);
	case 2:
		System.out.print("Enter Your Amont Deposit: ");
		int deposit=sc.nextInt();
		 newbal=deposit+bal;
		System.out.println("Newbal: "+newbal);
	case 3:
		System.out.print("Enter Your Withdral Amout: ");
		int withdral=sc.nextInt();
		  int amo=bal-withdral;
		  System.out.println("Your Account balnce: "+amo);
	case 4:
		System.out.println("Chal beta Nikal");
		
	}
}
}

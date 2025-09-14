package Method_Question;
import java.util.*;
public class SimpleInterest_Question {
    static void calculateinterest(int p, int R, int T) {
    	   int SI=(p*T*R)/100;
    	   System.out.print("SimpleInterest: "+SI);
    }
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter P: ");
         int p=sc.nextInt();
         
     	System.out.print("Enter T: ");
        int T=sc.nextInt();
        
    	System.out.print("Enter R: ");
        int R=sc.nextInt();
        
        calculateinterest(p,R,T);
        
	}

}

package String_Question;
import java.util.*;
public class Words_Reverse_String {

	public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter String: ");
   String st=sc.nextLine();
     String [] st2=st.split(" ");
     for(int i=st2.length - 1; i>=0; i--) {
    	 System.out.print(st2[i]+" ");
     }

	}

}

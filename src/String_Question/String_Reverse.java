package String_Question;
import java.util.*;
public class String_Reverse {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter String: ");
	String st=sc.nextLine();
	String temp=st.strip();
	
	String rev="";
	int len=st.length();
	int i=len-1;
	while(i>=0) {
	 rev=rev+st.charAt(i);
		i--;
	}
	 System.out.println("Reversed String: " + rev);
	 
if(temp.equals(rev)) {
	System.out.println("Yes Palindrome String");
}
else {
	System.out.println("No Palindrome String");
}
	}

}


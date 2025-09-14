package String_Question;
import java.util.*;
public class FindTotal_alphabets {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String: ");
		String st=sc.nextLine();
		int alphabets=0;
		int digits=0;
		int special=0;
		for(int i=0; i<st.length(); i++) {
			char ch=st.charAt(i);
			if((ch>='a' && ch<='z') || (ch>='A' && ch<='z')){
				alphabets++;
			}else if(ch>='0' && ch<='9') {
				digits++;
			}else {
				special++;
			}
			
		}
		System.out.println("Alphabets: "+ alphabets);
		System.out.println("Digits: "+ digits);
		System.out.print("Special: "+ special);
		

	}

}

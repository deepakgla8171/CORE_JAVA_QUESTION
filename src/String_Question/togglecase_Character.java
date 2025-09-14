package String_Question;
 import java.util.*;
public class togglecase_Character {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String: ");
		String st=sc.nextLine();
		String st1="";
		for(int i=0; i<st.length(); i++) {
			char ch=st.charAt(i);
			if(ch>=65 && ch<=90) {
				st1=st1+(char)(ch+32);
			}
			else if(ch>=97 && ch<=122) {
				st1=st1+(char)(ch-32);
			}
			else 
				st1=st1+ch;
			
		}
			System.out.println(st1);
		}
	}




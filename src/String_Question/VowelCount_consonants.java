package String_Question;

import java.util.Scanner;
public class VowelCount_consonants {
public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String: ");
		String st=sc.nextLine();
		int vowels=0;
		int consonants=0;
		String st1=st.toLowerCase();
		for(int i=0; i<st1.length(); i++) {
			char ch=st.charAt(i);
			if(ch>='a' && ch<='z') {
				if(ch=='a' || ch=='e'|| ch=='i' || ch=='o' || ch=='u') {
					vowels++;
				}else {
					consonants++;
				}
			}
			}
		System.out.println("Vowels: "+vowels);
		System.out.print("Consonants: "  +consonants);
	

}
}

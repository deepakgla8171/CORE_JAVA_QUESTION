package statementquestion;

import java.util.Scanner;
class age{
    public static void main(String[] args) {
        float age;
         Scanner sc=new Scanner(System.in);
        
        System.out.print("Enter Your Age: ");
        age=sc.nextFloat();
        if(age>=18){
            System.out.print("You are direv");
        }
        else{
            System.out.print("You are not direv");
        }
    }
}

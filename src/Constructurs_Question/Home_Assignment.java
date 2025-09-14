package Constructurs_Question;




public class Home_Assignment {

      String name;
       int age;


 public Home_Assignment(String name, int age) {
    this.name = name;
     this.age = age;
 }

 public String getName() { return name; }
 public int getAge() { return age; }


 public String toString() {
     return "Name: " + name + ", Age: " + age;
 }


 public static void main(String[] args) {
	 Home_Assignment p1 = new Home_Assignment("Deepak Kumar", 21);
	 Home_Assignment p2 = new Home_Assignment("Mohit", 20);
     System.out.println(p1);
     System.out.println(p2);
 }
}

package Lab_Sheet_2;

public class MathOperations {

    public int add(int a, int b) {
        return a + b;
    }
    public double add(double a, double b) {
        return a + b;
    }
    public static void main(String[] args) {
        MathOperations mo = new MathOperations();
        int sum1 = mo.add(5, 3);
        System.out.println(sum1);  
        double sum2 = mo.add(4.5, 6.5);
        System.out.println(sum2);  
    }
}

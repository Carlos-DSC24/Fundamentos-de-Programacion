import java.util.Scanner;

public class Problema024 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a: ");
        double a = sc.nextDouble();
        System.out.print("b: ");
        double b = sc.nextDouble();
        System.out.print("c: ");
        double c = sc.nextDouble();
        double d = (b * b) - 4 * a * c;
        double x1 = 0, x2 = 0;
        if (a != 0 && d >= 0) {
            x1 = (-b + Math.sqrt(d)) / (2 * a);
            x2 = (-b - Math.sqrt(d)) / (2 * a);
        }
        System.out.println("x1: " + x1);
        System.out.println("x2: " + x2);
    }
}

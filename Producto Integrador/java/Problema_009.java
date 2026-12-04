import java.util.Scanner;
public class Problema_009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Radio: ");
        double r = sc.nextDouble();
        double a = 3.14159 * Math.pow(r, 2);
        System.out.printf("Area: %.4f%n", a);
        sc.close();
    }
}

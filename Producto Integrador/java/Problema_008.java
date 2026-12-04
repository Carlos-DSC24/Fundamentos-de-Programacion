import java.util.Scanner;
public class Problema_008 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Capital: ");
        double c = sc.nextDouble();
        System.out.print("Tasa de interes (%): ");
        double r = sc.nextDouble();
        System.out.print("Tiempo: ");
        double t = sc.nextDouble();
        double m = Math.pow(1 + r / 100.0, t) * c;
        double i = m - c;
        System.out.printf("Interes: %.2f%n", i);
        System.out.printf("Monto: %.2f%n", m);
        sc.close();
    }
}

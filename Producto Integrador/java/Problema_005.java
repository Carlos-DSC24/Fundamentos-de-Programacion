import java.util.Scanner;
public class Problema_005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero (a): ");
        double a = sc.nextDouble();
        System.out.print("Indice (n): ");
        double n = sc.nextDouble();
        double r = Math.pow(a, 1.0 / n);
        System.out.printf("Raiz: %.4f%n", r);
        sc.close();
    }
}

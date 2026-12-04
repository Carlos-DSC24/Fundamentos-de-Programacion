import java.util.Scanner;
public class Problema_020 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Consumo: ");
        double c = sc.nextDouble();
        double d = (c <= 100.0) ? c * 0.10 : (c <= 200.0) ? c * 0.20 : c * 0.30;
        double i = (c - d) * 0.19;
        double p = c - d + i;
        System.out.printf("Descuento: %.2f%nImpuesto: %.2f%nImporte a pagar: %.2f%n", d, i, p);
        sc.close();
    }
}

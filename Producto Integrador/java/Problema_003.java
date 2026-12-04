import java.util.Scanner;
public class Problema_003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Valor de venta: ");
        double vv = sc.nextDouble();
        double igv = vv * 0.19;
        double pv = vv + igv;
        System.out.printf("IGV: %.2f%n", igv);
        System.out.printf("Precio de venta: %.2f%n", pv);
        sc.close();
    }
}

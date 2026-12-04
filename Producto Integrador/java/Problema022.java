import java.util.Scanner;

public class Problema022 {
    public static void main(String[] args) {
        final double DG = 0.15, DA = 0.2, RG = 0.1, RA = 0.05;
        Scanner sc = new Scanner(System.in);
        System.out.print("Monto de compra: ");
        double mc = sc.nextDouble();
        System.out.print("Tipo de cliente (G/A): ");
        char tc = sc.next().charAt(0);
        System.out.print("Forma de pago (C/P): ");
        char fp = sc.next().charAt(0);
        double m, tp;
        if (tc == 'G') {
            if (fp == 'C') {
                m = mc * DG; tp = mc - m;
                System.out.println("Descuento 15%: " + m);
            } else {
                m = mc * RG; tp = mc + m;
                System.out.println("Recargo 10%: " + m);
            }
        } else {
            if (fp == 'C') {
                m = mc * DA; tp = mc - m;
                System.out.println("Descuento 20%: " + m);
            } else {
                m = mc * RA; tp = mc + m;
                System.out.println("Recargo 5%: " + m);
            }
        }
        System.out.println("Total a pagar: " + tp);
    }
}

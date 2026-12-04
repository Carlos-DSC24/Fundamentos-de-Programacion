import java.util.Scanner;

public class Problema033 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Colegio (N/P): ");
        char c = sc.next().charAt(0);
        System.out.print("Nivel (A/B/C): ");
        char n = sc.next().charAt(0);
        int p = 0;
        if (c == 'N') {
            p = switch (n) { case 'A' -> 300; case 'B' -> 200; case 'C' -> 100; default -> 0; };
        } else if (c == 'P') {
            p = switch (n) { case 'A' -> 400; case 'B' -> 300; case 'C' -> 200; default -> 0; };
        }
        System.out.println("Importe a pagar: " + p);
    }
}

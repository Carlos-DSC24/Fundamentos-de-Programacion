import java.util.Scanner;

public class Problema048 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero base 10: ");
        int n = sc.nextInt();
        System.out.print("Base destino: ");
        int b = sc.nextInt();
        int nb = 0, p = 1;
        while (n > 0) {
            int d = n % b;
            nb += d * p;
            p *= 10;
            n /= b;
        }
        System.out.println("Numero convertido: " + nb);
    }
}

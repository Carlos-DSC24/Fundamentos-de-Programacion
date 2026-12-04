import java.util.Scanner;

public class Problema066 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int n2 = sc.nextInt();
        int a = n1, b = n2;
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        int mcm = (n1 * n2) / a;
        System.out.println("MCM: " + mcm);
    }
}

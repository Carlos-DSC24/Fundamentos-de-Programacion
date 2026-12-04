import java.util.Scanner;

public class Problema050 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        System.out.print("Base origen: ");
        int b = sc.nextInt();
        int n10 = 0, p = 1;
        while (n > 0) {
            int d = n % 10;
            n10 += d * p;
            p *= b;
            n /= 10;
        }
        System.out.println("Numero base 10: " + n10);
    }
}

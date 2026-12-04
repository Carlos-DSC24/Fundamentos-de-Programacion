import java.util.Scanner;

public class Problema047 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int t = n, ni = 0;
        while (t > 0) {
            int d = t % 10;
            ni = (ni * 10) + d;
            t /= 10;
        }
        String r = (n == ni) ? "ES CAPICUA" : "NO ES CAPICUA";
        System.out.println("Resultado: " + r);
    }
}

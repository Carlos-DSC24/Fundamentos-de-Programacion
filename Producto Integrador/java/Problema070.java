import java.util.Scanner;

public class Problema070 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Terminos: ");
        int n = sc.nextInt();
        double pi = 0.0;
        int sig = 1;
        for (int i = 1; i <= n; i++) {
            pi += sig * (4.0 / (2 * i - 1));
            sig *= -1;
        }
        System.out.println("Valor de PI: " + pi);
    }
}

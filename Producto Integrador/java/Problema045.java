import java.util.Scanner;

public class Problema045 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int m = 0;
        while (n > 0) {
            int d = n % 10;
            if (d > m) m = d;
            n /= 10;
        }
        System.out.println("Digito mayor: " + m);
    }
}

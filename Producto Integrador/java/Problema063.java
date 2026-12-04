import java.util.Scanner;

public class Problema063 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int c = 0;
        for (int i = 1; i <= n; i++) if (n % i == 0) c++;
        System.out.println("Cantidad divisores: " + c);
    }
}

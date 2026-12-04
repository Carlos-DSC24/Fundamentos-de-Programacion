import java.util.Scanner;

public class Problema064 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int s = 0;
        for (int i = 1; i <= n / 2; i++) if (n % i == 0) s += i;
        String r = (n == s && n > 0) ? "ES PERFECTO" : "NO ES PERFECTO";
        System.out.println("Resultado: " + r);
    }
}

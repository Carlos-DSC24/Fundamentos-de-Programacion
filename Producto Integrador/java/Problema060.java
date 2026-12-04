import java.util.Scanner;

public class Problema060 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int n2 = sc.nextInt();
        int s1 = 0, s2 = 0;
        for (int i = 1; i <= n1 / 2; i++) if (n1 % i == 0) s1 += i;
        for (int i = 1; i <= n2 / 2; i++) if (n2 % i == 0) s2 += i;
        String r = (n1 == s2 && n2 == s1) ? "SON AMIGOS" : "NO SON AMIGOS";
        System.out.println("Resultado: " + r);
    }
}

import java.util.Scanner;

public class Problema058 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        boolean flag = n > 1;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                flag = false;
                break;
            }
        }
        String r = flag ? "ES PRIMO" : "NO ES PRIMO";
        System.out.println("Resultado: " + r);
    }
}

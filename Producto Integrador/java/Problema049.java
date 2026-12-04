import java.util.Scanner;

public class Problema049 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        System.out.print("Base: ");
        int b = sc.nextInt();
        String r = "SI PERTENECE";
        while (n > 0) {
            int d = n % 10;
            if (d >= b) {
                r = "NO PERTENECE";
                break;
            }
            n /= 10;
        }
        System.out.println("Resultado: " + r);
    }
}

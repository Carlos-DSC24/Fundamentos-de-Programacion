import java.util.Scanner;

public class Problema068 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cantidad de terminos: ");
        int n = sc.nextInt();
        int a = 0, b = 1, s = 0;
        for (int i = 1; i <= n; i++) {
            s += a;
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println("Suma Fibonacci: " + s);
    }
}

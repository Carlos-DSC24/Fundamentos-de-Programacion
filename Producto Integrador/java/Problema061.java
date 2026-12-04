import java.util.Scanner;

public class Problema061 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int n2 = sc.nextInt();
        int p = 0;
        for (int i = 1; i <= n2; i++) p += n1;
        System.out.println("Producto: " + p);
    }
}
